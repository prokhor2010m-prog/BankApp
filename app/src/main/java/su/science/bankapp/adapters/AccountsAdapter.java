package su.science.bankapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import su.science.bankapp.R;
import su.science.bankapp.models.Account;
import java.text.DecimalFormat;
import java.util.List;

public class AccountsAdapter extends RecyclerView.Adapter<AccountsAdapter.AccountViewHolder> {
    
    private List<Account> accountList;
    private OnAccountClickListener listener;
    
    public interface OnAccountClickListener {
        void onAccountClick(Account account);
    }
    
    public AccountsAdapter(List<Account> accountList, OnAccountClickListener listener) {
        this.accountList = accountList;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public AccountViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_account, parent, false);
        return new AccountViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull AccountViewHolder holder, int position) {
        Account account = accountList.get(position);
        holder.bind(account);
        
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAccountClick(account);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return accountList.size();
    }
    
    static class AccountViewHolder extends RecyclerView.ViewHolder {
        private TextView tvAccountName, tvAccountNumber, tvBalance, tvCurrency, tvOpenDate;
        private DecimalFormat df = new DecimalFormat("#,###.00");
        
        public AccountViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAccountName = itemView.findViewById(R.id.tvAccountName);
            tvAccountNumber = itemView.findViewById(R.id.tvAccountNumber);
            tvBalance = itemView.findViewById(R.id.tvBalance);
            tvCurrency = itemView.findViewById(R.id.tvCurrency);
            tvOpenDate = itemView.findViewById(R.id.tvOpenDate);
        }
        
        public void bind(Account account) {
            tvAccountName.setText(account.getAccountName());
            tvAccountNumber.setText("Счет: •••• " + 
                    account.getAccountNumber().substring(account.getAccountNumber().length() - 4));
            tvBalance.setText(df.format(account.getBalance()));
            tvCurrency.setText(account.getCurrency());
            tvOpenDate.setText("Открыт: " + account.getOpenDate());
        }
    }
}