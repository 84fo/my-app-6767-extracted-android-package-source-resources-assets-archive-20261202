package p371q;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.annotation.NonNull;
import p183i.C6366a;

/* JADX INFO: renamed from: q.v */
/* JADX INFO: loaded from: classes.dex */
public class C10200v extends RatingBar {

    /* JADX INFO: renamed from: a */
    public final C10196t f38403a;

    public C10200v(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24253J);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Bitmap bitmapM40842b = this.f38403a.m40842b();
        if (bitmapM40842b != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapM40842b.getWidth() * getNumStars(), i10, 0), getMeasuredHeight());
        }
    }

    public C10200v(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10196t c10196t = new C10196t(this);
        this.f38403a = c10196t;
        c10196t.mo40843c(attributeSet, i10);
    }
}
