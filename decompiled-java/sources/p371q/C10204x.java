package p371q;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import p183i.C6366a;

/* JADX INFO: renamed from: q.x */
/* JADX INFO: loaded from: classes.dex */
public class C10204x extends SeekBar {

    /* JADX INFO: renamed from: a */
    public final C10206y f38433a;

    public C10204x(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24255L);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f38433a.m40886h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f38433a.m40887i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f38433a.m40885g(canvas);
    }

    public C10204x(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C10203w0.m40878a(this, getContext());
        C10206y c10206y = new C10206y(this);
        this.f38433a = c10206y;
        c10206y.mo40843c(attributeSet, i10);
    }
}
