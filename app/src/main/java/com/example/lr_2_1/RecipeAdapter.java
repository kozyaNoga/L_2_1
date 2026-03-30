package com.example.lr_2_1;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import android.widget.Filter;
import android.widget.Filterable;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.ViewHolder> implements Filterable{
    private final LayoutInflater inflater;
    private final List<Recipe> recipes;
    private List<Recipe> recipesFull;
    private String selectedCuisine = "All";
    private String selectedType = "All";
    private final OnRecipeClickListener onClickListener;

    public void setCuisineFilter(String cuisine) {
        this.selectedCuisine = cuisine;
        getFilter().filter("");
    }
    public void setTypeFilter(String type) {
        this.selectedType = type;
        getFilter().filter("");
    }
    RecipeAdapter(Context context, List<Recipe> recipes, OnRecipeClickListener onClickListener) {
        this.recipes = recipes;
        this.recipesFull = new ArrayList<>(recipes);
        this.inflater = LayoutInflater.from(context);
        this.onClickListener = onClickListener;
    }

    interface OnRecipeClickListener{
        void onRecipeClick(Recipe recipe, int position);
    }
    @Override
    public Filter getFilter() {
        return recipeFilter;
    }
    private Filter recipeFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Recipe> filteredList = new ArrayList<>();
            for (Recipe item : recipesFull) {
                boolean matchesCuisine = selectedCuisine.equalsIgnoreCase("All") ||
                        item.getCuisine().equalsIgnoreCase(selectedCuisine);

                boolean matchesType = selectedType.equalsIgnoreCase("All") ||
                        item.getType().equalsIgnoreCase(selectedType);

                if (matchesCuisine && matchesType) {
                    filteredList.add(item);
                }
            }

            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            recipes.clear();
            recipes.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };
    @Override
    public RecipeAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(RecipeAdapter.ViewHolder holder, int position) {
        Recipe recipe = recipes.get(position);
        holder.pictureView.setImageResource(recipe.getPicture());
        holder.nameView.setText(recipe.getName());
        holder.typeView.setText(recipe.getType());
        holder.cuisinView.setText(recipe.getCuisine());
        holder.itemView.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v)
            {
                int currentPos = holder.getBindingAdapterPosition();

                if (currentPos != RecyclerView.NO_POSITION) {
                    Recipe currentRecipe = recipes.get(currentPos);
                    onClickListener.onRecipeClick(currentRecipe, currentPos);
                }
            }
        });
    }
    @Override
    public int getItemCount() {
        return recipes.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView pictureView;
        final TextView nameView, typeView, cuisinView;
        ViewHolder(View view){
            super(view);
            pictureView = view.findViewById(R.id.picture);
            nameView = view.findViewById(R.id.name);
            typeView = view.findViewById(R.id.type);
            cuisinView = view.findViewById(R.id.cuisine);
        }
    }
}
