package com.example.final_project.ui.main

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.final_project.R
import com.example.final_project.adapter.RecipeAdapter
import com.example.final_project.api.RetrofitClient
import com.example.final_project.databinding.FragmentSearchBinding
import com.example.final_project.dp.AppDatabase
import com.example.final_project.dp.SharedPreference
import com.example.final_project.dp.toFavorite
import com.example.final_project.repository.RecipeRepository
import com.example.final_project.ui.auth.AuthActivity
import com.example.final_project.view_model.RecipeViewModel
import com.example.final_project.view_model.RecipeViewModelFactory

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: RecipeViewModel
    private lateinit var adapter: RecipeAdapter



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val toolbar = view.findViewById<Toolbar>(R.id.login_toolbar)
        (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)
        setHasOptionsMenu(true)
        (activity as AppCompatActivity).apply {
            setSupportActionBar(binding.searchToolbar)
            supportActionBar?.setDisplayShowTitleEnabled(false)
        }

        val dao = AppDatabase.getInstance(requireContext()).favoriteRecipeDao()
        val api = RetrofitClient.api
        val repository = RecipeRepository(api, dao)
        val factory = RecipeViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[RecipeViewModel::class.java]

        adapter = RecipeAdapter(
            onItemClick = { recipe ->
                val action = SearchFragmentDirections.actionSearchFragmentToDetailsFragment(recipe)
                findNavController().navigate(action)
            },
            onLoveClick = { recipe ->
                viewModel.saveFavoriteRecipe(recipe.toFavorite())
            }
        )

        binding.searchRecyclerview.layoutManager = LinearLayoutManager(requireContext())
        binding.searchRecyclerview.adapter = adapter

        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.searchMeals(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        viewModel.searchResults.observe(viewLifecycleOwner) {
            adapter.submitList(it)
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
                findNavController().navigate(R.id.action_search_to_about_creator)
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
