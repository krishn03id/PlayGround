package io.github.krishn03id.eyesafe;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

/** A generated cloth cover until an imported thumbnail is available. */
final class LibraryCover extends FrameLayout {
    private static final int[][] PALETTES = {
            {0xff523a24, 0xff2c241b, 0xffe5b26b}, {0xff25424f, 0xff1b272c, 0xff7cc7e8},
            {0xff3b4a2b, 0xff24281d, 0xffa8d38d}, {0xff4f2c3c, 0xff2b1e25, 0xfff09bb4},
            {0xff383254, 0xff211f2e, 0xffbfb5f5}, {0xff4c382c, 0xff2a221d, 0xffe6a87c}
    };

    LibraryCover(Ui ui, Book book, LibraryAdapter.Listener listener, boolean compact) {
        super(ui.context);
        int[] palette = PALETTES[Math.abs(book.title.hashCode() % PALETTES.length)];
        GradientDrawable cloth = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{palette[0], palette[1]});
        cloth.setCornerRadius(ui.dp(7));
        cloth.setStroke(ui.dp(1), 0x30ffffff);
        setBackground(cloth);
        setClipToOutline(true);
        setElevation(ui.dp(3));
        setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS);

        LinearLayout print = ui.column();
        print.setPadding(ui.dp(13), ui.dp(8), ui.dp(7), ui.dp(6));
        TextView format = ui.label(book.format.toUpperCase(Locale.ROOT), compact ? 9 : 10, palette[2]);
        format.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        format.setLetterSpacing(.12f);
        print.addView(format);
        TextView title = ui.label(book.title, compact ? 13 : 16, 0xfff3efe6);
        title.setTypeface(Typeface.create("serif", Typeface.BOLD));
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setMaxLines(4);
        title.setEllipsize(TextUtils.TruncateAt.END);
        print.addView(title, new LinearLayout.LayoutParams(-1, 0, 1));
        print.addView(ui.label(book.pageCount + "p   ✦", compact ? 9 : 11, palette[2]));
        addView(print, new LayoutParams(-1, -1));

        ImageView thumbnail = new ImageView(ui.context);
        thumbnail.setScaleType(ImageView.ScaleType.CENTER_CROP);
        thumbnail.setTag(book.id);
        thumbnail.setTag(R.id.library_list, print);
        addView(thumbnail, new LayoutParams(-1, -1));
        View binding = new View(ui.context);
        binding.setBackgroundColor(0x32ffffff);
        LayoutParams edge = new LayoutParams(ui.dp(1), -1);
        edge.leftMargin = ui.dp(6);
        addView(binding, edge);
        if (book.endPage >= 0) {
            View ribbon = new View(ui.context);
            ribbon.setBackgroundColor(0xffcd9352);
            LayoutParams corner = new LayoutParams(ui.dp(8), ui.dp(19), Gravity.TOP | Gravity.RIGHT);
            corner.rightMargin = ui.dp(9);
            addView(ribbon, corner);
        }
        if (book.id != null) listener.cover(book, thumbnail);
    }
}
