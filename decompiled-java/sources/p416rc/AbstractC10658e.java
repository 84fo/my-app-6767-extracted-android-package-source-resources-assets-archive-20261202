package p416rc;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: rc.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10658e {

    /* JADX INFO: renamed from: a */
    public final int f39666a;

    /* JADX INFO: renamed from: rc.e$a */
    public class a extends AbstractC10658e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CarouselLayoutManager f39667b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.f39667b = carouselLayoutManager;
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: a */
        public void mo42039a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f10 = rectF2.top;
            float f11 = rectF3.top;
            if (f10 < f11 && rectF2.bottom > f11) {
                float f12 = f11 - f10;
                rectF.top += f12;
                rectF3.top += f12;
            }
            float f13 = rectF2.bottom;
            float f14 = rectF3.bottom;
            if (f13 <= f14 || rectF2.top >= f14) {
                return;
            }
            float f15 = f13 - f14;
            rectF.bottom = Math.max(rectF.bottom - f15, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f15, rectF2.top);
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: e */
        public float mo42040e(RecyclerView.C0771r c0771r) {
            return ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin;
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: f */
        public RectF mo42041f(float f10, float f11, float f12, float f13) {
            return new RectF(0.0f, f12, f11, f10 - f12);
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: g */
        public int mo42042g() {
            return this.f39667b.m4335b0();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: h */
        public int mo42043h() {
            return mo42042g();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: i */
        public int mo42044i() {
            return this.f39667b.m4349i0();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: j */
        public int mo42045j() {
            return this.f39667b.m4370s0() - this.f39667b.m4351j0();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: k */
        public int mo42046k() {
            return mo42047l();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: l */
        public int mo42047l() {
            return 0;
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: m */
        public void mo42048m(View view, int i10, int i11) {
            int iMo42044i = mo42044i();
            this.f39667b.m4296E0(view, iMo42044i, i10, iMo42044i + m42051p(view), i11);
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: n */
        public void mo42049n(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.bottom <= rectF3.top) {
                float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                rectF.bottom = fFloor;
                rectF.top = Math.min(rectF.top, fFloor);
            }
            if (rectF2.top >= rectF3.bottom) {
                float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                rectF.top = fCeil;
                rectF.bottom = Math.max(fCeil, rectF.bottom);
            }
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: o */
        public void mo42050o(View view, Rect rect, float f10, float f11) {
            view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
        }

        /* JADX INFO: renamed from: p */
        public int m42051p(View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return this.f39667b.m4330X(view) + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin;
        }
    }

    /* JADX INFO: renamed from: rc.e$b */
    public class b extends AbstractC10658e {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CarouselLayoutManager f39668b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.f39668b = carouselLayoutManager;
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: a */
        public void mo42039a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f10 = rectF2.left;
            float f11 = rectF3.left;
            if (f10 < f11 && rectF2.right > f11) {
                float f12 = f11 - f10;
                rectF.left += f12;
                rectF2.left += f12;
            }
            float f13 = rectF2.right;
            float f14 = rectF3.right;
            if (f13 <= f14 || rectF2.left >= f14) {
                return;
            }
            float f15 = f13 - f14;
            rectF.right = Math.max(rectF.right - f15, rectF.left);
            rectF2.right = Math.max(rectF2.right - f15, rectF2.left);
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: e */
        public float mo42040e(RecyclerView.C0771r c0771r) {
            return ((ViewGroup.MarginLayoutParams) c0771r).rightMargin + ((ViewGroup.MarginLayoutParams) c0771r).leftMargin;
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: f */
        public RectF mo42041f(float f10, float f11, float f12, float f13) {
            return new RectF(f13, 0.0f, f11 - f13, f10);
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: g */
        public int mo42042g() {
            return this.f39668b.m4335b0() - this.f39668b.m4347h0();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: h */
        public int mo42043h() {
            return this.f39668b.m12632G2() ? mo42044i() : mo42045j();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: i */
        public int mo42044i() {
            return 0;
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: j */
        public int mo42045j() {
            return this.f39668b.m4370s0();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: k */
        public int mo42046k() {
            return this.f39668b.m12632G2() ? mo42045j() : mo42044i();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: l */
        public int mo42047l() {
            return this.f39668b.m4354k0();
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: m */
        public void mo42048m(View view, int i10, int i11) {
            int iMo42047l = mo42047l();
            this.f39668b.m4296E0(view, i10, iMo42047l, i11, iMo42047l + m42052p(view));
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: n */
        public void mo42049n(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.right <= rectF3.left) {
                float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                rectF.right = fFloor;
                rectF.left = Math.min(rectF.left, fFloor);
            }
            if (rectF2.left >= rectF3.right) {
                float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                rectF.left = fCeil;
                rectF.right = Math.max(fCeil, rectF.right);
            }
        }

        @Override // p416rc.AbstractC10658e
        /* JADX INFO: renamed from: o */
        public void mo42050o(View view, Rect rect, float f10, float f11) {
            view.offsetLeftAndRight((int) (f11 - (rect.left + f10)));
        }

        /* JADX INFO: renamed from: p */
        public int m42052p(View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            return this.f39668b.m4329W(view) + ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin;
        }
    }

    public /* synthetic */ AbstractC10658e(int i10, a aVar) {
        this(i10);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC10658e m42036b(CarouselLayoutManager carouselLayoutManager) {
        return new b(0, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC10658e m42037c(CarouselLayoutManager carouselLayoutManager, int i10) {
        if (i10 == 0) {
            return m42036b(carouselLayoutManager);
        }
        if (i10 == 1) {
            return m42038d(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC10658e m42038d(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo42039a(RectF rectF, RectF rectF2, RectF rectF3);

    /* JADX INFO: renamed from: e */
    public abstract float mo42040e(RecyclerView.C0771r c0771r);

    /* JADX INFO: renamed from: f */
    public abstract RectF mo42041f(float f10, float f11, float f12, float f13);

    /* JADX INFO: renamed from: g */
    public abstract int mo42042g();

    /* JADX INFO: renamed from: h */
    public abstract int mo42043h();

    /* JADX INFO: renamed from: i */
    public abstract int mo42044i();

    /* JADX INFO: renamed from: j */
    public abstract int mo42045j();

    /* JADX INFO: renamed from: k */
    public abstract int mo42046k();

    /* JADX INFO: renamed from: l */
    public abstract int mo42047l();

    /* JADX INFO: renamed from: m */
    public abstract void mo42048m(View view, int i10, int i11);

    /* JADX INFO: renamed from: n */
    public abstract void mo42049n(RectF rectF, RectF rectF2, RectF rectF3);

    /* JADX INFO: renamed from: o */
    public abstract void mo42050o(View view, Rect rect, float f10, float f11);

    public AbstractC10658e(int i10) {
        this.f39666a = i10;
    }
}
