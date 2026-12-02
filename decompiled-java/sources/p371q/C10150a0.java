package p371q;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p549x2.C12778g;

/* JADX INFO: renamed from: q.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10150a0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public TextView f38139a;

    /* JADX INFO: renamed from: b */
    public TextClassifier f38140b;

    /* JADX INFO: renamed from: q.a0$a */
    public static final class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static TextClassifier m40505a(@NonNull TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public C10150a0(@NonNull TextView textView) {
        this.f38139a = (TextView) C12778g.m48587g(textView);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public TextClassifier m40503a() {
        TextClassifier textClassifier = this.f38140b;
        return textClassifier == null ? a.m40505a(this.f38139a) : textClassifier;
    }

    /* JADX INFO: renamed from: b */
    public void m40504b(TextClassifier textClassifier) {
        this.f38140b = textClassifier;
    }
}
