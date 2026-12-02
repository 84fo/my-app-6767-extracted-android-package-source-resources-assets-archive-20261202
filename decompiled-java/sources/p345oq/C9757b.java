package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.selfie.view.Pi2CircleMaskView;
import com.withpersona.sdk2.inquiry.selfie.view.Pi2ProgressArcView;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C9757b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f36631a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final View f36632b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Pi2CircleMaskView f36633c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ThemeableLottieAnimationView f36634d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ImageView f36635e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final View f36636f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final View f36637g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Pi2ProgressArcView f36638h;

    public C9757b(@NonNull View view, @NonNull View view2, @NonNull Pi2CircleMaskView pi2CircleMaskView, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ImageView imageView, @NonNull View view3, @NonNull View view4, @NonNull Pi2ProgressArcView pi2ProgressArcView) {
        this.f36631a = view;
        this.f36632b = view2;
        this.f36633c = pi2CircleMaskView;
        this.f36634d = themeableLottieAnimationView;
        this.f36635e = imageView;
        this.f36636f = view3;
        this.f36637g = view4;
        this.f36638h = pi2ProgressArcView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9757b m39097a(@NonNull View view) {
        View viewM43000a;
        View viewM43000a2;
        int i10 = C8344x.f31395d;
        View viewM43000a3 = C10881b.m43000a(view, i10);
        if (viewM43000a3 != null) {
            i10 = C8344x.f31407l;
            Pi2CircleMaskView pi2CircleMaskView = (Pi2CircleMaskView) C10881b.m43000a(view, i10);
            if (pi2CircleMaskView != null) {
                i10 = C8344x.f31415t;
                ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                if (themeableLottieAnimationView != null) {
                    i10 = C8344x.f31416u;
                    ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                    if (imageView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C8344x.f31420y))) != null && (viewM43000a2 = C10881b.m43000a(view, (i10 = C8344x.f31363A))) != null) {
                        i10 = C8344x.f31375M;
                        Pi2ProgressArcView pi2ProgressArcView = (Pi2ProgressArcView) C10881b.m43000a(view, i10);
                        if (pi2ProgressArcView != null) {
                            return new C9757b(view, viewM43000a3, pi2CircleMaskView, themeableLottieAnimationView, imageView, viewM43000a, viewM43000a2, pi2ProgressArcView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C9757b m39098b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(C8351y.f31435b, viewGroup);
        return m39097a(viewGroup);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    public View getRoot() {
        return this.f36631a;
    }
}
