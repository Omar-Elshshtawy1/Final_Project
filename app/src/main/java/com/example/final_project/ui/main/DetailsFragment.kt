package com.example.final_project.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.final_project.R
import com.example.final_project.databinding.FragmentRecipeDetailBinding
import com.example.final_project.dp.Recipe

class DetailsFragment : Fragment() {
    private var _binding: FragmentRecipeDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var recipe: Recipe

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecipeDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = DetailsFragmentArgs.fromBundle(requireArguments())
        recipe = args.recipe

        binding.detailTitle.text = recipe.name
        binding.instructions.text = recipe.instructions
        binding.ingredients.text = recipe.getIngredientsList().joinToString("\n")

        binding.youtubeWebView.settings.javaScriptEnabled = true
        binding.youtubeWebView.settings.loadWithOverviewMode = true
        binding.youtubeWebView.settings.useWideViewPort = true

        recipe.youtubeLink?.let { youtubeUrl ->
            val videoId = youtubeUrl.substringAfter("v=")
            val embedUrl = "https://www.youtube.com/embed/$videoId"

            binding.youtubeWebView.visibility = View.VISIBLE
            binding.youtubeWebView.loadData(
                "<iframe width=\"100%\" height=\"100%\" src=\"$embedUrl\" frameborder=\"0\" allowfullscreen></iframe>",
                "text/html",
                "utf-8"
            )
        }

        Glide.with(requireContext())
            .load(recipe.imageUrl)
            .into(binding.detailImage)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
