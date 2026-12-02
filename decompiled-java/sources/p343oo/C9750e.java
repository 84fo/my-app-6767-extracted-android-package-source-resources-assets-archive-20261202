package p343oo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import no.C8832c3;
import no.C8837d3;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oo.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C9750e implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f36604a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f36605b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final FrameLayout f36606c;

    public C9750e(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3) {
        this.f36604a = frameLayout;
        this.f36605b = frameLayout2;
        this.f36606c = frameLayout3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9750e m39075a(@NonNull View view) {
        int i10 = C8832c3.f33648e;
        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
        if (frameLayout != null) {
            i10 = C8832c3.f33650g;
            FrameLayout frameLayout2 = (FrameLayout) C10881b.m43000a(view, i10);
            if (frameLayout2 != null) {
                return new C9750e((FrameLayout) view, frameLayout, frameLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C9750e m39076c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8837d3.f33677e, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39075a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f36604a;
    }
}
