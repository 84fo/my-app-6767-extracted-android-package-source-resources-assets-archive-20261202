package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.governmentid.captureTips.StaticCaptureTipsView;
import com.withpersona.sdk2.inquiry.governmentid.view.ScanningView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.SpotlightView;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p509vo.C12212n3;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C0878b implements InterfaceC10880a {

    /* JADX INFO: renamed from: A */
    @NonNull
    public final PreviewView f4062A;

    /* JADX INFO: renamed from: B */
    @NonNull
    public final ProgressBar f4063B;

    /* JADX INFO: renamed from: C */
    @NonNull
    public final LottieAnimationView f4064C;

    /* JADX INFO: renamed from: D */
    @NonNull
    public final ScanningView f4065D;

    /* JADX INFO: renamed from: E */
    @NonNull
    public final SpotlightView f4066E;

    /* JADX INFO: renamed from: F */
    @NonNull
    public final Guideline f4067F;

    /* JADX INFO: renamed from: G */
    @NonNull
    public final StaticCaptureTipsView f4068G;

    /* JADX INFO: renamed from: H */
    @NonNull
    public final TextView f4069H;

    /* JADX INFO: renamed from: I */
    @NonNull
    public final Space f4070I;

    /* JADX INFO: renamed from: J */
    @NonNull
    public final TextView f4071J;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f4072a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Space f4073b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Camera2PreviewView f4074c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ProgressBar f4075d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ConstraintLayout f4076e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final Button f4077f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Space f4078g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextView f4079h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f4080i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f4081j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final LinearLayout f4082k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final Guideline f4083l;

    /* JADX INFO: renamed from: m */
    @NonNull
    public final ToggleButton f4084m;

    /* JADX INFO: renamed from: n */
    @NonNull
    public final TextView f4085n;

    /* JADX INFO: renamed from: o */
    @NonNull
    public final FrameLayout f4086o;

    /* JADX INFO: renamed from: p */
    @NonNull
    public final Pi2NavigationBar f4087p;

    /* JADX INFO: renamed from: q */
    @NonNull
    public final View f4088q;

    /* JADX INFO: renamed from: r */
    @NonNull
    public final ImageView f4089r;

    /* JADX INFO: renamed from: s */
    @NonNull
    public final ConstraintLayout f4090s;

    /* JADX INFO: renamed from: t */
    @NonNull
    public final ThemeableLottieAnimationView f4091t;

    /* JADX INFO: renamed from: u */
    @NonNull
    public final ConstraintLayout f4092u;

    /* JADX INFO: renamed from: v */
    @NonNull
    public final TextView f4093v;

    /* JADX INFO: renamed from: w */
    @NonNull
    public final Barrier f4094w;

    /* JADX INFO: renamed from: x */
    @NonNull
    public final FrameLayout f4095x;

    /* JADX INFO: renamed from: y */
    @NonNull
    public final View f4096y;

    /* JADX INFO: renamed from: z */
    @NonNull
    public final Barrier f4097z;

    public C0878b(@NonNull FrameLayout frameLayout, @NonNull Space space, @NonNull Camera2PreviewView camera2PreviewView, @NonNull ProgressBar progressBar, @NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Space space2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull LinearLayout linearLayout, @NonNull Guideline guideline, @NonNull ToggleButton toggleButton, @NonNull TextView textView4, @NonNull FrameLayout frameLayout2, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull View view, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ThemeableLottieAnimationView themeableLottieAnimationView, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView5, @NonNull Barrier barrier, @NonNull FrameLayout frameLayout3, @NonNull View view2, @NonNull Barrier barrier2, @NonNull PreviewView previewView, @NonNull ProgressBar progressBar2, @NonNull LottieAnimationView lottieAnimationView, @NonNull ScanningView scanningView, @NonNull SpotlightView spotlightView, @NonNull Guideline guideline2, @NonNull StaticCaptureTipsView staticCaptureTipsView, @NonNull TextView textView6, @NonNull Space space3, @NonNull TextView textView7) {
        this.f4072a = frameLayout;
        this.f4073b = space;
        this.f4074c = camera2PreviewView;
        this.f4075d = progressBar;
        this.f4076e = constraintLayout;
        this.f4077f = button;
        this.f4078g = space2;
        this.f4079h = textView;
        this.f4080i = textView2;
        this.f4081j = textView3;
        this.f4082k = linearLayout;
        this.f4083l = guideline;
        this.f4084m = toggleButton;
        this.f4085n = textView4;
        this.f4086o = frameLayout2;
        this.f4087p = pi2NavigationBar;
        this.f4088q = view;
        this.f4089r = imageView;
        this.f4090s = constraintLayout2;
        this.f4091t = themeableLottieAnimationView;
        this.f4092u = constraintLayout3;
        this.f4093v = textView5;
        this.f4094w = barrier;
        this.f4095x = frameLayout3;
        this.f4096y = view2;
        this.f4097z = barrier2;
        this.f4062A = previewView;
        this.f4063B = progressBar2;
        this.f4064C = lottieAnimationView;
        this.f4065D = scanningView;
        this.f4066E = spotlightView;
        this.f4067F = guideline2;
        this.f4068G = staticCaptureTipsView;
        this.f4069H = textView6;
        this.f4070I = space3;
        this.f4071J = textView7;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0878b m5320a(@NonNull View view) {
        View viewM43000a;
        View viewM43000a2;
        int i10 = C12212n3.f44817h;
        Space space = (Space) C10881b.m43000a(view, i10);
        if (space != null) {
            i10 = C12212n3.f44819i;
            Camera2PreviewView camera2PreviewView = (Camera2PreviewView) C10881b.m43000a(view, i10);
            if (camera2PreviewView != null) {
                i10 = C12212n3.f44823k;
                ProgressBar progressBar = (ProgressBar) C10881b.m43000a(view, i10);
                if (progressBar != null) {
                    i10 = C12212n3.f44827m;
                    ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                    if (constraintLayout != null) {
                        i10 = C12212n3.f44829n;
                        Button button = (Button) C10881b.m43000a(view, i10);
                        if (button != null) {
                            i10 = C12212n3.f44831o;
                            Space space2 = (Space) C10881b.m43000a(view, i10);
                            if (space2 != null) {
                                i10 = C12212n3.f44833p;
                                TextView textView = (TextView) C10881b.m43000a(view, i10);
                                if (textView != null) {
                                    i10 = C12212n3.f44851y;
                                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                    if (textView2 != null) {
                                        i10 = C12212n3.f44853z;
                                        TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                        if (textView3 != null) {
                                            i10 = C12212n3.f44763B;
                                            LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
                                            if (linearLayout != null) {
                                                i10 = C12212n3.f44767D;
                                                Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
                                                if (guideline != null) {
                                                    i10 = C12212n3.f44775H;
                                                    ToggleButton toggleButton = (ToggleButton) C10881b.m43000a(view, i10);
                                                    if (toggleButton != null) {
                                                        i10 = C12212n3.f44785M;
                                                        TextView textView4 = (TextView) C10881b.m43000a(view, i10);
                                                        if (textView4 != null) {
                                                            i10 = C12212n3.f44802Z;
                                                            FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
                                                            if (frameLayout != null) {
                                                                i10 = C12212n3.f44810d0;
                                                                Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                                                                if (pi2NavigationBar != null && (viewM43000a = C10881b.m43000a(view, (i10 = C12212n3.f44812e0))) != null) {
                                                                    i10 = C12212n3.f44814f0;
                                                                    ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                                                                    if (imageView != null) {
                                                                        i10 = C12212n3.f44816g0;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) C10881b.m43000a(view, i10);
                                                                        if (constraintLayout2 != null) {
                                                                            i10 = C12212n3.f44818h0;
                                                                            ThemeableLottieAnimationView themeableLottieAnimationView = (ThemeableLottieAnimationView) C10881b.m43000a(view, i10);
                                                                            if (themeableLottieAnimationView != null) {
                                                                                i10 = C12212n3.f44820i0;
                                                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) C10881b.m43000a(view, i10);
                                                                                if (constraintLayout3 != null) {
                                                                                    i10 = C12212n3.f44822j0;
                                                                                    TextView textView5 = (TextView) C10881b.m43000a(view, i10);
                                                                                    if (textView5 != null) {
                                                                                        i10 = C12212n3.f44830n0;
                                                                                        Barrier barrier = (Barrier) C10881b.m43000a(view, i10);
                                                                                        if (barrier != null) {
                                                                                            i10 = C12212n3.f44832o0;
                                                                                            FrameLayout frameLayout2 = (FrameLayout) C10881b.m43000a(view, i10);
                                                                                            if (frameLayout2 != null && (viewM43000a2 = C10881b.m43000a(view, (i10 = C12212n3.f44834p0))) != null) {
                                                                                                i10 = C12212n3.f44836q0;
                                                                                                Barrier barrier2 = (Barrier) C10881b.m43000a(view, i10);
                                                                                                if (barrier2 != null) {
                                                                                                    i10 = C12212n3.f44838r0;
                                                                                                    PreviewView previewView = (PreviewView) C10881b.m43000a(view, i10);
                                                                                                    if (previewView != null) {
                                                                                                        i10 = C12212n3.f44842t0;
                                                                                                        ProgressBar progressBar2 = (ProgressBar) C10881b.m43000a(view, i10);
                                                                                                        if (progressBar2 != null) {
                                                                                                            i10 = C12212n3.f44852y0;
                                                                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) C10881b.m43000a(view, i10);
                                                                                                            if (lottieAnimationView != null) {
                                                                                                                i10 = C12212n3.f44854z0;
                                                                                                                ScanningView scanningView = (ScanningView) C10881b.m43000a(view, i10);
                                                                                                                if (scanningView != null) {
                                                                                                                    i10 = C12212n3.f44764B0;
                                                                                                                    SpotlightView spotlightView = (SpotlightView) C10881b.m43000a(view, i10);
                                                                                                                    if (spotlightView != null) {
                                                                                                                        i10 = C12212n3.f44768D0;
                                                                                                                        Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                                                                                                                        if (guideline2 != null) {
                                                                                                                            i10 = C12212n3.f44770E0;
                                                                                                                            StaticCaptureTipsView staticCaptureTipsView = (StaticCaptureTipsView) C10881b.m43000a(view, i10);
                                                                                                                            if (staticCaptureTipsView != null) {
                                                                                                                                i10 = C12212n3.f44784L0;
                                                                                                                                TextView textView6 = (TextView) C10881b.m43000a(view, i10);
                                                                                                                                if (textView6 != null) {
                                                                                                                                    i10 = C12212n3.f44786M0;
                                                                                                                                    Space space3 = (Space) C10881b.m43000a(view, i10);
                                                                                                                                    if (space3 != null) {
                                                                                                                                        i10 = C12212n3.f44792P0;
                                                                                                                                        TextView textView7 = (TextView) C10881b.m43000a(view, i10);
                                                                                                                                        if (textView7 != null) {
                                                                                                                                            return new C0878b((FrameLayout) view, space, camera2PreviewView, progressBar, constraintLayout, button, space2, textView, textView2, textView3, linearLayout, guideline, toggleButton, textView4, frameLayout, pi2NavigationBar, viewM43000a, imageView, constraintLayout2, themeableLottieAnimationView, constraintLayout3, textView5, barrier, frameLayout2, viewM43000a2, barrier2, previewView, progressBar2, lottieAnimationView, scanningView, spotlightView, guideline2, staticCaptureTipsView, textView6, space3, textView7);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0878b m5321c(@NonNull LayoutInflater layoutInflater) {
        return m5322d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C0878b m5322d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44886b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5320a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f4072a;
    }
}
