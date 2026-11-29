package io.github.krishn03id.eyesafe;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

final class LibraryAdapter extends RecyclerView.Adapter<LibraryAdapter.Holder> {
    interface Listener {
        void open(Book book);
        void manage(Book book, View anchor);
        void cover(Book book, ImageView image);
    }
    private final List<Book> books = new ArrayList<>();
    private final Ui ui;
    private final Listener listener;
    private final boolean shelf;

    LibraryAdapter(Ui ui, boolean shelf, Listener listener) {
        this.ui = ui;
        this.shelf = shelf;
        this.listener = listener;
    }

    void books(List<Book> values) { books.clear(); books.addAll(values); notifyDataSetChanged(); }
    @Override public int getItemCount() { return books.size(); }
    @Override public Holder onCreateViewHolder(ViewGroup parent, int type) {
        LinearLayout card = ui.column();
        int pad = ui.dp(8);
        card.setPadding(pad, pad, pad, pad);
        card.setBackground(ui.shape(shelf ? ui.background : ui.surface, 12));
        RecyclerView.LayoutParams params = new RecyclerView.LayoutParams(-1, -2);
        params.setMargins(pad, 0, pad, pad);
        card.setLayoutParams(params);
        FrameLayout cover = new FrameLayout(ui.context);
        card.addView(cover, new LinearLayout.LayoutParams(-1, ui.dp(shelf ? 134 : 100)));
        if (shelf) {
            View ledge = new View(ui.context);
            ledge.setBackgroundColor(0xff805b40);
            card.addView(ledge, new LinearLayout.LayoutParams(-1, ui.dp(6)));
        }
        TextView title = ui.heading("", 15);
        title.setMaxLines(2);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        card.addView(title);
        TextView info = ui.label("", 12, ui.muted);
        card.addView(info);
        Button more = ui.button("Manage", false, null);
        card.addView(more);
        return new Holder(card, cover, title, info, more);
    }
    @Override public void onBindViewHolder(Holder holder, int pos) {
        Book book = books.get(pos);
        holder.cover.removeAllViews();
        holder.cover.addView(new LibraryCover(ui, book, listener, shelf));
        holder.title.setText(book.title);
        holder.info.setText("Page " + (book.page + 1) + " of " + book.pageCount);
        holder.itemView.setOnClickListener(v -> listener.open(book));
        holder.more.setContentDescription("Manage " + book.title);
        holder.more.setOnClickListener(v -> listener.manage(book, v));
    }
    static final class Holder extends RecyclerView.ViewHolder {
        final FrameLayout cover;
        final TextView title, info;
        final Button more;
        Holder(View item, FrameLayout cover, TextView title, TextView info, Button more) {
            super(item); this.cover = cover; this.title = title; this.info = info; this.more = more;
        }
    }
}
