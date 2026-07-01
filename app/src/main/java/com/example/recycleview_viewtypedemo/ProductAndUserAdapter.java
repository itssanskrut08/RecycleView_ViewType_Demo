package com.example.recycleview_viewtypedemo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAndUserAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final static int PRODUCT_VIEW_TYPE = 1;
    private final static int USER_VIEW_TYPE = 2;

    private ArrayList<User> userArrayList;
    private ArrayList<Product> productArrayList;

    public ProductAndUserAdapter(ArrayList<User> userArrayList, ArrayList<Product> productArrayList) {
        this.userArrayList = userArrayList;
        this.productArrayList = productArrayList;
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView txtViewProductName, txtViewProductPrice;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            txtViewProductName = itemView.findViewById(R.id.txtViewProductName);
            txtViewProductPrice = itemView.findViewById(R.id.txtViewProductPrice);
        }
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView txtViewUserName, txtViewUserCity;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            txtViewUserName = itemView.findViewById(R.id.txtViewUserName);
            txtViewUserCity = itemView.findViewById(R.id.txtViewUserCity);
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        if (viewType == PRODUCT_VIEW_TYPE) {
            View productView = layoutInflater.inflate(R.layout.product_view, null);
            return new ProductViewHolder(productView);
        } else {
            View userView = layoutInflater.inflate(R.layout.user_view_holder, null);
            return new UserViewHolder(userView);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ProductViewHolder) {
            ProductViewHolder productViewHolder = (ProductViewHolder) holder;
            Product product = productArrayList.get(position / 2);
            productViewHolder.txtViewProductName.setText(product.getProductName());
            productViewHolder.txtViewProductPrice.setText(String.valueOf(product.getProductPrice()));
        } else if (holder instanceof UserViewHolder) {
            UserViewHolder userViewHolder = (UserViewHolder) holder;
            User user = userArrayList.get((position - 1) / 2);
            userViewHolder.txtViewUserName.setText(user.getUserName());
            userViewHolder.txtViewUserCity.setText(user.getUserCity());
        }
    }

    @Override
    public int getItemCount() {
        return userArrayList.size() + productArrayList.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position % 2 == 0) {
            return PRODUCT_VIEW_TYPE;
        } else {
            return USER_VIEW_TYPE;
        }
    }
}

