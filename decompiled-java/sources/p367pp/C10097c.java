package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import np.C8941g0;
import np.C8943h0;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C10097c implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f37917a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FloatingActionButton f37918b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FragmentContainerView f37919c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final FragmentContainerView f37920d;

    public C10097c(@NonNull FrameLayout frameLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.f37917a = frameLayout;
        this.f37918b = floatingActionButton;
        this.f37919c = fragmentContainerView;
        this.f37920d = fragmentContainerView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10097c m40281a(@NonNull View view) {
        int i10 = C8941g0.f34100c;
        FloatingActionButton floatingActionButton = (FloatingActionButton) C10881b.m43000a(view, i10);
        if (floatingActionButton != null) {
            i10 = C8941g0.f34102e;
            FragmentContainerView fragmentContainerView = (FragmentContainerView) C10881b.m43000a(view, i10);
            if (fragmentContainerView != null) {
                i10 = C8941g0.f34107j;
                FragmentContainerView fragmentContainerView2 = (FragmentContainerView) C10881b.m43000a(view, i10);
                if (fragmentContainerView2 != null) {
                    return new C10097c((FrameLayout) view, floatingActionButton, fragmentContainerView, fragmentContainerView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10097c m40282c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8943h0.f34117c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m40281a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f37917a;
    }
}
