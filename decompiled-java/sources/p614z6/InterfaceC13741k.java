package p614z6;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: z6.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ)\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, m29992d2 = {"Lz6/k;", "Landroid/view/View;", "T", "Lz6/i;", "Lz6/g;", "a", "(Leu/b;)Ljava/lang/Object;", "i", "()Lz6/g;", "Lz6/a;", "getWidth", "()Lz6/a;", "getHeight", BuildConfig.FLAVOR, "paramSize", "viewSize", "paddingSize", "c", "(III)Lz6/a;", "Landroid/view/ViewTreeObserver;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "victim", BuildConfig.FLAVOR, "d", "(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "getView", "()Landroid/view/View;", "view", BuildConfig.FLAVOR, "e", "()Z", "subtractPadding", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC13741k<T extends View> extends InterfaceC13739i {

    /* JADX INFO: renamed from: z6.k$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC13741k<T> f50135a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewTreeObserver f50136b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f50137c;

        public a(InterfaceC13741k<T> interfaceC13741k, ViewTreeObserver viewTreeObserver, b bVar) {
            this.f50135a = interfaceC13741k;
            this.f50136b = viewTreeObserver;
            this.f50137c = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m52274a(Throwable th2) {
            this.f50135a.m52272d(this.f50136b, this.f50137c);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m52274a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: z6.k$b */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m29992d2 = {"z6/k$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", BuildConfig.FLAVOR, "onPreDraw", "()Z", "a", "Z", "isResumed", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean isResumed;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC13741k<T> f50139b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewTreeObserver f50140c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC1012n<Size> f50141d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC13741k<T> interfaceC13741k, ViewTreeObserver viewTreeObserver, InterfaceC1012n<? super Size> interfaceC1012n) {
            this.f50139b = interfaceC13741k;
            this.f50140c = viewTreeObserver;
            this.f50141d = interfaceC1012n;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            Size sizeM52273i = this.f50139b.m52273i();
            if (sizeM52273i != null) {
                this.f50139b.m52272d(this.f50140c, this);
                if (!this.isResumed) {
                    this.isResumed = true;
                    this.f50141d.resumeWith(C13946n.m52691b(sizeM52273i));
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ <T extends View> Object m52268b(InterfaceC13741k<T> interfaceC13741k, InterfaceC4681b<? super Size> interfaceC4681b) {
        Size sizeM52273i = interfaceC13741k.m52273i();
        if (sizeM52273i != null) {
            return sizeM52273i;
        }
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        ViewTreeObserver viewTreeObserver = interfaceC13741k.getView().getViewTreeObserver();
        b bVar = new b(interfaceC13741k, viewTreeObserver, c1020p);
        viewTreeObserver.addOnPreDrawListener(bVar);
        c1020p.mo5842j(new a(interfaceC13741k, viewTreeObserver, bVar));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y;
    }

    @Override // p614z6.InterfaceC13739i
    @Nullable
    /* JADX INFO: renamed from: a */
    default Object mo52258a(@NotNull InterfaceC4681b<? super Size> interfaceC4681b) {
        return m52268b(this, interfaceC4681b);
    }

    /* JADX INFO: renamed from: c */
    default InterfaceC13731a m52271c(int paramSize, int viewSize, int paddingSize) {
        if (paramSize == -2) {
            return InterfaceC13731a.b.f50116a;
        }
        int i10 = paramSize - paddingSize;
        if (i10 > 0) {
            return InterfaceC13731a.a.m52250a(C13732b.m52256a(i10));
        }
        int i11 = viewSize - paddingSize;
        if (i11 > 0) {
            return InterfaceC13731a.a.m52250a(C13732b.m52256a(i11));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    default void m52272d(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    /* JADX INFO: renamed from: e */
    default boolean mo52259e() {
        return true;
    }

    default InterfaceC13731a getHeight() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m52271c(layoutParams != null ? layoutParams.height : -1, getView().getHeight(), mo52259e() ? getView().getPaddingTop() + getView().getPaddingBottom() : 0);
    }

    @NotNull
    T getView();

    default InterfaceC13731a getWidth() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m52271c(layoutParams != null ? layoutParams.width : -1, getView().getWidth(), mo52259e() ? getView().getPaddingLeft() + getView().getPaddingRight() : 0);
    }

    /* JADX INFO: renamed from: i */
    default Size m52273i() {
        InterfaceC13731a height;
        InterfaceC13731a width = getWidth();
        if (width == null || (height = getHeight()) == null) {
            return null;
        }
        return new Size(width, height);
    }
}
