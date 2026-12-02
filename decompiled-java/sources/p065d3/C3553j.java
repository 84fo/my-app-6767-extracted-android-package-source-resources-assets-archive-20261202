package p065d3;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0368d;
import androidx.core.view.InterfaceC0421z;

/* JADX INFO: renamed from: d3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3553j implements InterfaceC0421z {
    /* JADX INFO: renamed from: b */
    public static CharSequence m18876b(Context context, ClipData.Item item, int i10) {
        if ((i10 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    /* JADX INFO: renamed from: c */
    public static void m18877c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // androidx.core.view.InterfaceC0421z
    /* JADX INFO: renamed from: a */
    public C0368d mo2479a(View view, C0368d c0368d) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c0368d);
        }
        if (c0368d.m2072d() == 2) {
            return c0368d;
        }
        ClipData clipDataM2070b = c0368d.m2070b();
        int iM2071c = c0368d.m2071c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < clipDataM2070b.getItemCount(); i10++) {
            CharSequence charSequenceM18876b = m18876b(context, clipDataM2070b.getItemAt(i10), iM2071c);
            if (charSequenceM18876b != null) {
                if (z10) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM18876b);
                } else {
                    m18877c(editable, charSequenceM18876b);
                    z10 = true;
                }
            }
        }
        return null;
    }
}
