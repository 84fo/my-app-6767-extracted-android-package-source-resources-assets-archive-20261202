package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.selfie.view.SelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.shared.p054ui.SpotlightView;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C9758c implements InterfaceC10880a {

    /* JADX INFO: renamed from: A */
    @NonNull
    public final SpotlightView f36639A;

    /* JADX INFO: renamed from: B */
    @NonNull
    public final Guideline f36640B;

    /* JADX INFO: renamed from: C */
    @NonNull
    public final TextView f36641C;

    /* JADX INFO: renamed from: D */
    @NonNull
    public final Space f36642D;

    /* JADX INFO: renamed from: E */
    @NonNull
    public final ImageView f36643E;

    /* JADX INFO: renamed from: F */
    @NonNull
    public final Space f36644F;

    /* JADX INFO: renamed from: G */
    @NonNull
    public final TextView f36645G;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36646a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f36647b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final CircularProgressIndicator f36648c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Space f36649d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ImageView f36650e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final Camera2PreviewView f36651f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final View f36652g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextView f36653h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f36654i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final View f36655j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final Guideline f36656k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final FrameLayout f36657l;

    /* JADX INFO: renamed from: m */
    @NonNull
    public final TextView f36658m;

    /* JADX INFO: renamed from: n */
    @NonNull
    public final TextView f36659n;

    /* JADX INFO: renamed from: o */
    @NonNull
    public final ProgressBar f36660o;

    /* JADX INFO: renamed from: p */
    @NonNull
    public final Pi2NavigationBar f36661p;

    /* JADX INFO: renamed from: q */
    @NonNull
    public final ImageView f36662q;

    /* JADX INFO: renamed from: r */
    @NonNull
    public final Barrier f36663r;

    /* JADX INFO: renamed from: s */
    @NonNull
    public final FrameLayout f36664s;

    /* JADX INFO: renamed from: t */
    @NonNull
    public final PreviewView f36665t;

    /* JADX INFO: renamed from: u */
    @NonNull
    public final CircularProgressIndicator f36666u;

    /* JADX INFO: renamed from: v */
    @NonNull
    public final TextView f36667v;

    /* JADX INFO: renamed from: w */
    @NonNull
    public final ConstraintLayout f36668w;

    /* JADX INFO: renamed from: x */
    @NonNull
    public final TextView f36669x;

    /* JADX INFO: renamed from: y */
    @NonNull
    public final View f36670y;

    /* JADX INFO: renamed from: z */
    @NonNull
    public final SelfieOverlayView f36671z;

    public C9758c(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull CircularProgressIndicator circularProgressIndicator, @NonNull Space space, @NonNull ImageView imageView, @NonNull Camera2PreviewView camera2PreviewView, @NonNull View view, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view2, @NonNull Guideline guideline, @NonNull FrameLayout frameLayout, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ProgressBar progressBar, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull ImageView imageView2, @NonNull Barrier barrier, @NonNull FrameLayout frameLayout2, @NonNull PreviewView previewView, @NonNull CircularProgressIndicator circularProgressIndicator2, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView7, @NonNull View view3, @NonNull SelfieOverlayView selfieOverlayView, @NonNull SpotlightView spotlightView, @NonNull Guideline guideline2, @NonNull TextView textView8, @NonNull Space space2, @NonNull ImageView imageView3, @NonNull Space space3, @NonNull TextView textView9) {
        this.f36646a = constraintLayout;
        this.f36647b = textView;
        this.f36648c = circularProgressIndicator;
        this.f36649d = space;
        this.f36650e = imageView;
        this.f36651f = camera2PreviewView;
        this.f36652g = view;
        this.f36653h = textView2;
        this.f36654i = textView3;
        this.f36655j = view2;
        this.f36656k = guideline;
        this.f36657l = frameLayout;
        this.f36658m = textView4;
        this.f36659n = textView5;
        this.f36660o = progressBar;
        this.f36661p = pi2NavigationBar;
        this.f36662q = imageView2;
        this.f36663r = barrier;
        this.f36664s = frameLayout2;
        this.f36665t = previewView;
        this.f36666u = circularProgressIndicator2;
        this.f36667v = textView6;
        this.f36668w = constraintLayout2;
        this.f36669x = textView7;
        this.f36670y = view3;
        this.f36671z = selfieOverlayView;
        this.f36639A = spotlightView;
        this.f36640B = guideline2;
        this.f36641C = textView8;
        this.f36642D = space2;
        this.f36643E = imageView3;
        this.f36644F = space3;
        this.f36645G = textView9;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9758c m39099a(@NonNull View view) {
        View viewM43000a;
        View viewM43000a2;
        View viewM43000a3;
        int i10 = C8344x.f31391b;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C8344x.f31393c;
            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) C10881b.m43000a(view, i10);
            if (circularProgressIndicator != null) {
                i10 = C8344x.f31401g;
                Space space = (Space) C10881b.m43000a(view, i10);
                if (space != null) {
                    i10 = C8344x.f31403h;
                    ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                    if (imageView != null) {
                        i10 = C8344x.f31404i;
                        Camera2PreviewView camera2PreviewView = (Camera2PreviewView) C10881b.m43000a(view, i10);
                        if (camera2PreviewView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C8344x.f31405j))) != null) {
                            i10 = C8344x.f31406k;
                            TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                            if (textView2 != null) {
                                i10 = C8344x.f31410o;
                                TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                if (textView3 != null && (viewM43000a2 = C10881b.m43000a(view, (i10 = C8344x.f31411p))) != null) {
                                    i10 = C8344x.f31412q;
                                    Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
                                    if (guideline != null) {
                                        i10 = C8344x.f31413r;
                                        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
                                        if (frameLayout != null) {
                                            i10 = C8344x.f31418w;
                                            TextView textView4 = (TextView) C10881b.m43000a(view, i10);
                                            if (textView4 != null) {
                                                i10 = C8344x.f31419x;
                                                TextView textView5 = (TextView) C10881b.m43000a(view, i10);
                                                if (textView5 != null) {
                                                    i10 = C8344x.f31365C;
                                                    ProgressBar progressBar = (ProgressBar) C10881b.m43000a(view, i10);
                                                    if (progressBar != null) {
                                                        i10 = C8344x.f31368F;
                                                        Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                                                        if (pi2NavigationBar != null) {
                                                            i10 = C8344x.f31370H;
                                                            ImageView imageView2 = (ImageView) C10881b.m43000a(view, i10);
                                                            if (imageView2 != null) {
                                                                i10 = C8344x.f31372J;
                                                                Barrier barrier = (Barrier) C10881b.m43000a(view, i10);
                                                                if (barrier != null) {
                                                                    i10 = C8344x.f31373K;
                                                                    FrameLayout frameLayout2 = (FrameLayout) C10881b.m43000a(view, i10);
                                                                    if (frameLayout2 != null) {
                                                                        i10 = C8344x.f31374L;
                                                                        PreviewView previewView = (PreviewView) C10881b.m43000a(view, i10);
                                                                        if (previewView != null) {
                                                                            i10 = C8344x.f31376N;
                                                                            CircularProgressIndicator circularProgressIndicator2 = (CircularProgressIndicator) C10881b.m43000a(view, i10);
                                                                            if (circularProgressIndicator2 != null) {
                                                                                i10 = C8344x.f31377O;
                                                                                TextView textView6 = (TextView) C10881b.m43000a(view, i10);
                                                                                if (textView6 != null) {
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                                    i10 = C8344x.f31380R;
                                                                                    TextView textView7 = (TextView) C10881b.m43000a(view, i10);
                                                                                    if (textView7 != null && (viewM43000a3 = C10881b.m43000a(view, (i10 = C8344x.f31381S))) != null) {
                                                                                        i10 = C8344x.f31382T;
                                                                                        SelfieOverlayView selfieOverlayView = (SelfieOverlayView) C10881b.m43000a(view, i10);
                                                                                        if (selfieOverlayView != null) {
                                                                                            i10 = C8344x.f31384V;
                                                                                            SpotlightView spotlightView = (SpotlightView) C10881b.m43000a(view, i10);
                                                                                            if (spotlightView != null) {
                                                                                                i10 = C8344x.f31386X;
                                                                                                Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                                                                                                if (guideline2 != null) {
                                                                                                    i10 = C8344x.f31392b0;
                                                                                                    TextView textView8 = (TextView) C10881b.m43000a(view, i10);
                                                                                                    if (textView8 != null) {
                                                                                                        i10 = C8344x.f31394c0;
                                                                                                        Space space2 = (Space) C10881b.m43000a(view, i10);
                                                                                                        if (space2 != null) {
                                                                                                            i10 = C8344x.f31396d0;
                                                                                                            ImageView imageView3 = (ImageView) C10881b.m43000a(view, i10);
                                                                                                            if (imageView3 != null) {
                                                                                                                i10 = C8344x.f31398e0;
                                                                                                                Space space3 = (Space) C10881b.m43000a(view, i10);
                                                                                                                if (space3 != null) {
                                                                                                                    i10 = C8344x.f31402g0;
                                                                                                                    TextView textView9 = (TextView) C10881b.m43000a(view, i10);
                                                                                                                    if (textView9 != null) {
                                                                                                                        return new C9758c(constraintLayout, textView, circularProgressIndicator, space, imageView, camera2PreviewView, viewM43000a, textView2, textView3, viewM43000a2, guideline, frameLayout, textView4, textView5, progressBar, pi2NavigationBar, imageView2, barrier, frameLayout2, previewView, circularProgressIndicator2, textView6, constraintLayout, textView7, viewM43000a3, selfieOverlayView, spotlightView, guideline2, textView8, space2, imageView3, space3, textView9);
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
    public static C9758c m39100c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31436c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39099a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36646a;
    }
}
