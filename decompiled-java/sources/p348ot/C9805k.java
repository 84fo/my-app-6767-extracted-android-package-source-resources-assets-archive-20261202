package p348ot;

import android.text.Spannable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: ot.k */
/* JADX INFO: loaded from: classes3.dex */
public class C9805k {

    /* JADX INFO: renamed from: a */
    public final WeakReference<TextView> f36918a;

    public C9805k(@NonNull TextView textView) {
        this.f36918a = new WeakReference<>(textView);
    }

    /* JADX INFO: renamed from: a */
    public static void m39205a(@NonNull Spannable spannable, @NonNull TextView textView) {
        C9805k[] c9805kArr = (C9805k[]) spannable.getSpans(0, spannable.length(), C9805k.class);
        if (c9805kArr != null) {
            for (C9805k c9805k : c9805kArr) {
                spannable.removeSpan(c9805k);
            }
        }
        spannable.setSpan(new C9805k(textView), 0, spannable.length(), 18);
    }
}
