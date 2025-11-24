package com.mytablayout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.mytablayout.databinding.ParentPageFragmentBinding

class ParentPageFragment: Fragment() {
    private lateinit var adapter: ViewPageAdapter
    private var _binding: ParentPageFragmentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ParentPageFragmentBinding.inflate(
            layoutInflater,
            container,
            false
        )

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        with(binding) {
            val tableLayout = tableLayout
            val viewPage = viewPage

            adapter = ViewPageAdapter(this@ParentPageFragment)
            viewPage.adapter = this@ParentPageFragment.adapter

            TabLayoutMediator(tableLayout, viewPage) { tab, position ->
                when(position) {
                    0 -> tab.text= "Primeiro"
                    1 -> tab.text = "Segundo"
                    2 -> tab.text = "Terceiro"
                }
            }.attach()

        }
    }
}