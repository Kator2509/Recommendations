package com.recommendations

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.recommendations.model.Tip

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textDay: TextView = itemView.findViewById(R.id.textDay)
        private val textTitle: TextView = itemView.findViewById(R.id.textTitle)
        private val imageTip: ImageView = itemView.findViewById(R.id.imageTip)
        private val textShortDesc: TextView = itemView.findViewById(R.id.textShortDesc)

        fun bind(tip: Tip) {
            val context = itemView.context
            textDay.text = tip.dayNumber.toString()
            textTitle.text = context.getString(tip.titleRes)
            imageTip.setImageResource(tip.imageRes)
            imageTip.contentDescription = context.getString(tip.titleRes)
            textShortDesc.text = context.getString(tip.descRes)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        holder.bind(tip)
        holder.itemView.setOnClickListener { onItemClick(tip) }
    }

    override fun getItemCount(): Int = tips.size
}