package su.science.bankapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import su.science.bankapp.R;
import su.science.bankapp.models.Transaction;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class TransactionsAdapter extends RecyclerView.Adapter<TransactionsAdapter.TransactionViewHolder> {
    
    private List<Transaction> transactionList;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
    private DecimalFormat df = new DecimalFormat("#,###.00");
    
    public TransactionsAdapter(List<Transaction> transactionList) {
        this.transactionList = transactionList;
    }
    
    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactionList.get(position);
        holder.bind(transaction);
    }
    
    @Override
    public int getItemCount() {
        return transactionList.size();
    }
    
    class TransactionViewHolder extends RecyclerView.ViewHolder {
        private TextView tvType, tvAmount, tvDescription, tvDate, tvMerchant;
        
        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvType = itemView.findViewById(R.id.tvType);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvMerchant = itemView.findViewById(R.id.tvMerchant);
        }
        
        public void bind(Transaction transaction) {
            tvType.setText(transaction.getType());
            tvDescription.setText(transaction.getDescription());
            tvDate.setText(dateFormat.format(transaction.getDate()));
            tvMerchant.setText(transaction.getMerchant());
            
            double amount = transaction.getAmount();
            if (amount >= 0) {
                tvAmount.setText("+" + df.format(amount));
                tvAmount.setTextColor(itemView.getContext().getResources()
                        .getColor(android.R.color.holo_green_dark));
            } else {
                tvAmount.setText(df.format(amount));
                tvAmount.setTextColor(itemView.getContext().getResources()
                        .getColor(android.R.color.holo_red_dark));
            }
        }
    }
}