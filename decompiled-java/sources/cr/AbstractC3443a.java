package cr;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p369pu.InterfaceC10125n;
import p438s5.InterfaceC10880a;
import p488ut.C11911b;
import p488ut.InterfaceC11910a;
import p488ut.InterfaceC11913d;
import p514vt.C12356a;
import p602yq.C13362a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cr.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004B)\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR1\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR*\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m29992d2 = {"Lcr/a;", "Ls5/a;", "T", "Lyq/a;", "Lut/d;", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", BuildConfig.FLAVOR, "inflateFn", "<init>", "(Lpu/n;)V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "C0", "(Landroid/content/Context;)V", "inflater", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "J0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lut/a;", BuildConfig.FLAVOR, "c", "()Lut/a;", "h0", "Lpu/n;", "getInflateFn", "()Lpu/n;", "Lut/b;", "i0", "Lut/b;", "f2", "()Lut/b;", "setAndroidInjector", "(Lut/b;)V", "androidInjector", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC3443a<T extends InterfaceC10880a> extends C13362a<T> implements InterfaceC11913d {

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, T> inflateFn;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public C11911b<Object> androidInjector;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3443a(@NotNull InterfaceC10125n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> inflateFn) {
        Intrinsics.checkNotNullParameter(inflateFn, "inflateFn");
        this.inflateFn = inflateFn;
    }

    @Override // p602yq.C13362a, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C12356a.m47790b(this);
        super.mo6963C0(context);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NotNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.mo6840J0(inflater, container, savedInstanceState);
        m50980e2(this.inflateFn.invoke(inflater, container, Boolean.FALSE));
        View root = m50977b2().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p488ut.InterfaceC11913d
    @Nullable
    /* JADX INFO: renamed from: c */
    public InterfaceC11910a<Object> mo18296c() {
        return m18297f2();
    }

    @NotNull
    /* JADX INFO: renamed from: f2 */
    public final C11911b<Object> m18297f2() {
        C11911b<Object> c11911b = this.androidInjector;
        if (c11911b != null) {
            return c11911b;
        }
        Intrinsics.m30319u("androidInjector");
        return null;
    }
}
