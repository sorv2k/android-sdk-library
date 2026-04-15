package com.sorv2k.utilsdk.sample

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sorv2k.utilsdk.sample.databinding.ItemDemoBinding
import com.sorv2k.utilsdk.sample.databinding.ItemHeaderBinding

/**
 * RecyclerView adapter for the SDK demo screen.
 *
 * Supports two view types:
 * - [VIEW_TYPE_HEADER] — full-width section label
 * - [VIEW_TYPE_RESULT] — two-line function name + value row
 */
class DemoAdapter(private val items: List<DemoItem>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_HEADER = 0
        private const val VIEW_TYPE_RESULT = 1
    }

    override fun getItemViewType(position: Int): Int = when (items[position]) {
        is DemoItem.Header -> VIEW_TYPE_HEADER
        is DemoItem.Result -> VIEW_TYPE_RESULT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_TYPE_HEADER -> HeaderViewHolder(
                ItemHeaderBinding.inflate(inflater, parent, false)
            )
            else -> ResultViewHolder(
                ItemDemoBinding.inflate(inflater, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is DemoItem.Header -> (holder as HeaderViewHolder).bind(item)
            is DemoItem.Result -> (holder as ResultViewHolder).bind(item)
        }
    }

    override fun getItemCount(): Int = items.size

    // ── ViewHolder classes ────────────────────────────────────────────────────

    class HeaderViewHolder(private val binding: ItemHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: DemoItem.Header) {
            binding.tvHeader.text = item.title
        }
    }

    class ResultViewHolder(private val binding: ItemDemoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: DemoItem.Result) {
            binding.tvLabel.text = item.label
            binding.tvValue.text = item.value
            val colorRes = if (item.isError) android.R.color.holo_red_dark
                           else android.R.color.darker_gray
            binding.tvValue.setTextColor(
                ContextCompat.getColor(binding.root.context, colorRes)
            )
        }
    }
}
