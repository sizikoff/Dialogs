package com.amicus.myapplication;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Created by sizik on 16.09.2025.
 */
public class StateAdapter extends RecyclerView.Adapter<StateAdapter.ViewHolder> {

    interface OnStateClickListener{
        void onStateClick(State state,int position);
    }

    OnStateClickListener onClickListener;
    LayoutInflater inflater;
    List<State> states;

    public StateAdapter(Context context,List<State> states,OnStateClickListener onClickListener) {
        this.onClickListener = onClickListener;
        this.states = states;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_item,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        State state = states.get(position);
        holder.flagView.setImageResource(state.getFlagResource());
        holder.nameView.setText(state.getName());
        holder.capitalView.setText(state.getCapital());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onClickListener.onStateClick(state,position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return states.size() ;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView flagView;
        TextView nameView,capitalView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            flagView = itemView.findViewById(R.id.flag);
            nameView = itemView.findViewById(R.id.name);
            capitalView = itemView.findViewById(R.id.capital);
        }
    }
}
