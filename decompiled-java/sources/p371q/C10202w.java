package p371q;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0368d;
import androidx.core.view.C0400o0;

/* JADX INFO: renamed from: q.w */
/* JADX INFO: loaded from: classes.dex */
public final class C10202w {

    /* JADX INFO: renamed from: q.w$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m40876a(@NonNull DragEvent dragEvent, @NonNull TextView textView, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                C0400o0.m2263c0(textView, new C0368d.a(dragEvent.getClipData(), 3).m2074a());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        /* JADX INFO: renamed from: b */
        public static boolean m40877b(@NonNull DragEvent dragEvent, @NonNull View view, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            C0400o0.m2263c0(view, new C0368d.a(dragEvent.getClipData(), 3).m2074a());
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m40873a(@NonNull View view, @NonNull DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && C0400o0.m2225C(view) != null) {
            Activity activityM40875c = m40875c(view);
            if (activityM40875c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m40876a(dragEvent, (TextView) view, activityM40875c) : a.m40877b(dragEvent, view, activityM40875c);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m40874b(@NonNull TextView textView, int i10) {
        if (Build.VERSION.SDK_INT >= 31 || C0400o0.m2225C(textView) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C0400o0.m2263c0(textView, new C0368d.a(primaryClip, 1).m2076c(i10 != 16908322 ? 1 : 0).m2074a());
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static Activity m40875c(@NonNull View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
