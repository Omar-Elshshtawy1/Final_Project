package com.example.final_project.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.final_project.R
import com.example.final_project.adapter.RecipeAdapter
import com.example.final_project.api.RetrofitClient
import com.example.final_project.databinding.FragmentFavoriteBinding
import com.example.final_project.dp.AppDatabase
import com.example.final_project.dp.SharedPreference
import com.example.final_project.dp.toFavorite
import com.example.final_project.dp.toRecipe
import com.example.final_project.repository.RecipeRepository
import com.example.final_project.ui.auth.AuthActivity
import com.example.final_project.view_model.RecipeViewModel
import com.example.final_project.view_model.RecipeViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!

    private lateinit var recipeAdapter: RecipeAdapter
    private lateinit var viewModel: RecipeViewModel



    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val toolbar = view.findViewById<Toolbar>(R.id.login_toolbar)
        (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)
        (activity as AppCompatActivity).apply {
            setSupportActionBar(binding.favoriteToolbar)
            supportActionBar?.setDisplayShowTitleEnabled(false)
        }

        setHasOptionsMenu(true)

        val dao = AppDatabase.getInstance(requireContext()).favoriteRecipeDao()
        val api = RetrofitClient.api
        val repository = RecipeRepository(api, dao)
        val viewModelFactory = RecipeViewModelFactory(repository)
        viewModel = viewModelFactory.create(RecipeViewModel::class.java)


        recipeAdapter = RecipeAdapter(
            onItemClick = { recipe ->
                val action = FavoriteFragmentDirections.actionFavoriteToDetails(recipe.toFavorite().toRecipe())
                findNavController().navigate(action)
            },
            onLoveClick = { recipe ->
                viewModel.deleteFavorite(recipe.toFavorite())
            }
        )


        binding.favorateRecipes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = recipeAdapter
        }

        lifecycleScope.launch {
            viewModel.getSavedRecipes().collectLatest { favorites ->
                recipeAdapter.submitList(favorites.map { it.toRecipe() })
                recipeAdapter.updateFavorites(favorites)
            }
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
                findNavController().navigate(R.id.action_favorite_to_about_creator)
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
