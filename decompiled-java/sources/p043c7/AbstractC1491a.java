package p043c7;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p097e7.InterfaceC4095e;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: c7.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0018\u0010\u0007R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u001e\u0010!\u001a\u0004\u0018\u00010\u001c8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, m29992d2 = {"Lc7/a;", "Landroid/view/View;", "T", "Lc7/d;", "Le7/e;", "Landroidx/lifecycle/f;", "<init>", "()V", "Ll6/n;", "placeholder", BuildConfig.FLAVOR, "b", "(Ll6/n;)V", "error", "c", "result", "a", "Landroidx/lifecycle/s;", "owner", "onStart", "(Landroidx/lifecycle/s;)V", "onStop", "image", "h", "f", BuildConfig.FLAVOR, "Z", "isStarted", "Landroid/graphics/drawable/Drawable;", "d", "()Landroid/graphics/drawable/Drawable;", "e", "(Landroid/graphics/drawable/Drawable;)V", "drawable", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC1491a<T extends View> implements InterfaceC1494d<T>, InterfaceC4095e, InterfaceC0690f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isStarted;

    @Override // p043c7.InterfaceC1493c
    /* JADX INFO: renamed from: a */
    public void mo5443a(@NotNull InterfaceC7463n result) {
        m8152h(result);
    }

    @Override // p043c7.InterfaceC1493c
    /* JADX INFO: renamed from: b */
    public void mo5444b(@Nullable InterfaceC7463n placeholder) {
        m8152h(placeholder);
    }

    @Override // p043c7.InterfaceC1493c
    /* JADX INFO: renamed from: c */
    public void mo5445c(@Nullable InterfaceC7463n error) {
        m8152h(error);
    }

    @Override // p097e7.InterfaceC4095e
    @Nullable
    /* JADX INFO: renamed from: d */
    public abstract Drawable mo8149d();

    /* JADX INFO: renamed from: e */
    public abstract void mo8150e(@Nullable Drawable drawable);

    /* JADX INFO: renamed from: f */
    public final void m8151f() {
        Object objMo8149d = mo8149d();
        Animatable animatable = objMo8149d instanceof Animatable ? (Animatable) objMo8149d : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m8152h(@Nullable InterfaceC7463n image) {
        Drawable drawableM31143a = image != null ? C7471v.m31143a(image, getView().getResources()) : null;
        Object objMo8149d = mo8149d();
        Animatable animatable = objMo8149d instanceof Animatable ? (Animatable) objMo8149d : null;
        if (animatable != null) {
            animatable.stop();
        }
        mo8150e(drawableM31143a);
        m8151f();
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onStart(@NotNull InterfaceC0716s owner) {
        this.isStarted = true;
        m8151f();
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onStop(@NotNull InterfaceC0716s owner) {
        this.isStarted = false;
        m8151f();
    }
}
