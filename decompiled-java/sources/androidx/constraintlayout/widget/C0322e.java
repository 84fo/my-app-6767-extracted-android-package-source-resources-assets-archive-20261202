package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.annotation.NonNull;
import p038c2.C1446e;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.e */
/* JADX INFO: loaded from: classes.dex */
public class C0322e extends View {

    /* JADX INFO: renamed from: a */
    public int f1911a;

    /* JADX INFO: renamed from: b */
    public View f1912b;

    /* JADX INFO: renamed from: c */
    public int f1913c;

    /* JADX INFO: renamed from: a */
    public void m1792a(ConstraintLayout constraintLayout) {
        if (this.f1912b == null) {
            return;
        }
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) getLayoutParams();
        ConstraintLayout.C0315b c0315b2 = (ConstraintLayout.C0315b) this.f1912b.getLayoutParams();
        c0315b2.f1721v0.m7840k1(0);
        C1446e.b bVarM7761A = c0315b.f1721v0.m7761A();
        C1446e.b bVar = C1446e.b.FIXED;
        if (bVarM7761A != bVar) {
            c0315b.f1721v0.m7843l1(c0315b2.f1721v0.m7805W());
        }
        if (c0315b.f1721v0.m7799T() != bVar) {
            c0315b.f1721v0.m7786M0(c0315b2.f1721v0.m7870x());
        }
        c0315b2.f1721v0.m7840k1(8);
    }

    /* JADX INFO: renamed from: b */
    public void m1793b(ConstraintLayout constraintLayout) {
        if (this.f1911a == -1 && !isInEditMode()) {
            setVisibility(this.f1913c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f1911a);
        this.f1912b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.C0315b) viewFindViewById.getLayoutParams()).f1697j0 = true;
            this.f1912b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f1912b;
    }

    public int getEmptyVisibility() {
        return this.f1913c;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f1911a == i10) {
            return;
        }
        View view = this.f1912b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C0315b) this.f1912b.getLayoutParams()).f1697j0 = false;
            this.f1912b = null;
        }
        this.f1911a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f1913c = i10;
    }
}
