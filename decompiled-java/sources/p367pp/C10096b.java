package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import np.C8941g0;
import np.C8943h0;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C10096b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f37914a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final View f37915b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FrameLayout f37916c;

    public C10096b(@NonNull View view, @NonNull View view2, @NonNull FrameLayout frameLayout) {
        this.f37914a = view;
        this.f37915b = view2;
        this.f37916c = frameLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10096b m40279a(@NonNull View view) {
        int i10 = C8941g0.f34106i;
        View viewM43000a = C10881b.m43000a(view, i10);
        if (viewM43000a != null) {
            i10 = C8941g0.f34110m;
            FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
            if (frameLayout != null) {
                return new C10096b(view, viewM43000a, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C10096b m40280b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(C8943h0.f34116b, viewGroup);
        return m40279a(viewGroup);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    public View getRoot() {
        return this.f37914a;
    }
}
