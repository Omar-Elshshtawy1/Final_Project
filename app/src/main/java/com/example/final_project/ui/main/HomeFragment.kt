package com.example.final_project.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.final_project.R
import com.example.final_project.dp.toFavorite
import com.example.final_project.adapter.RecipeAdapter
import com.example.final_project.api.RetrofitClient
import com.example.final_project.databinding.FragmentHomeBinding
import com.example.final_project.dp.AppDatabase
import com.example.final_project.dp.SharedPreference
import com.example.final_project.repository.RecipeRepository
import com.example.final_project.ui.auth.AuthActivity
import com.example.final_project.view_model.RecipeViewModel
import com.example.final_project.view_model.RecipeViewModelFactory

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var recipeAdapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)


    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (activity as AppCompatActivity).apply {
            setSupportActionBar(binding.customToolbar)
            supportActionBar?.setDisplayShowTitleEnabled(false)
        }

        val api = RetrofitClient.api
        val dao = AppDatabase.getInstance(requireContext()).favoriteRecipeDao()
        val repository = RecipeRepository(api, dao)
        val viewModelFactory = RecipeViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[RecipeViewModel::class.java]


        recipeAdapter = RecipeAdapter(
            onItemClick= { recipe ->
                val action = HomeFragmentDirections.actionHomeToDetails(recipe)
                findNavController().navigate(action)
            },
            onLoveClick = { recipe ->
                viewModel.saveFavoriteRecipe(recipe.toFavorite())
            }

        )

        binding.recipesMenu.layoutManager = LinearLayoutManager(requireContext())
        binding.recipesMenu.adapter = recipeAdapter

        viewModel.searchResults.observe(viewLifecycleOwner) {
            recipeAdapter.submitList(it)
        }

        viewModel.searchMeals("")
    }



    private fun setupRecyclerView() {
        recipeAdapter = RecipeAdapter(
            onItemClick = { recipe ->
                val action = HomeFragmentDirections.actionHomeToDetails(recipe)
                findNavController().navigate(action)
            },
            onLoveClick = { recipe ->
                viewModel.saveFavoriteRecipe(recipe.toFavorite())
            }
        )
        binding.recipesMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = recipeAdapter
        }
    }

    private fun observeRecipes() {
        viewModel.searchResults.observe(viewLifecycleOwner) {
            recipeAdapter.submitList(it)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.option_menu, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_signout -> {
              val sharedPref= SharedPreference(requireContext())
                sharedPref.setLoggedIn(false)

                val intent = Intent(requireContext(), AuthActivity::class.java)
                startActivity(intent)
                requireActivity().finish()

                true
            }
            R.id.action_about -> {
                findNavController().navigate(R.id.action_home_to_about_creator)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
