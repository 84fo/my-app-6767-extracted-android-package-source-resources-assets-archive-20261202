package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.selfie.view.OldSelfieOverlayView;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C9756a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36617a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Button f36618b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Camera2PreviewView f36619c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final View f36620d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f36621e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final TextView f36622f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final ProgressBar f36623g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Pi2NavigationBar f36624h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final Barrier f36625i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final FrameLayout f36626j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final PreviewView f36627k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final OldSelfieOverlayView f36628l;

    /* JADX INFO: renamed from: m */
    @NonNull
    public final TextView f36629m;

    /* JADX INFO: renamed from: n */
    @NonNull
    public final TextView f36630n;

    public C9756a(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Camera2PreviewView camera2PreviewView, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ProgressBar progressBar, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull Barrier barrier, @NonNull FrameLayout frameLayout, @NonNull PreviewView previewView, @NonNull OldSelfieOverlayView oldSelfieOverlayView, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f36617a = constraintLayout;
        this.f36618b = button;
        this.f36619c = camera2PreviewView;
        this.f36620d = view;
        this.f36621e = textView;
        this.f36622f = textView2;
        this.f36623g = progressBar;
        this.f36624h = pi2NavigationBar;
        this.f36625i = barrier;
        this.f36626j = frameLayout;
        this.f36627k = previewView;
        this.f36628l = oldSelfieOverlayView;
        this.f36629m = textView3;
        this.f36630n = textView4;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9756a m39093a(@NonNull View view) {
        View viewM43000a;
        int i10 = C8344x.f31403h;
        Button button = (Button) C10881b.m43000a(view, i10);
        if (button != null) {
            i10 = C8344x.f31404i;
            Camera2PreviewView camera2PreviewView = (Camera2PreviewView) C10881b.m43000a(view, i10);
            if (camera2PreviewView != null && (viewM43000a = C10881b.m43000a(view, (i10 = C8344x.f31405j))) != null) {
                i10 = C8344x.f31410o;
                TextView textView = (TextView) C10881b.m43000a(view, i10);
                if (textView != null) {
                    i10 = C8344x.f31417v;
                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                    if (textView2 != null) {
                        i10 = C8344x.f31365C;
                        ProgressBar progressBar = (ProgressBar) C10881b.m43000a(view, i10);
                        if (progressBar != null) {
                            i10 = C8344x.f31368F;
                            Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                            if (pi2NavigationBar != null) {
                                i10 = C8344x.f31372J;
                                Barrier barrier = (Barrier) C10881b.m43000a(view, i10);
                                if (barrier != null) {
                                    i10 = C8344x.f31373K;
                                    FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
                                    if (frameLayout != null) {
                                        i10 = C8344x.f31374L;
                                        PreviewView previewView = (PreviewView) C10881b.m43000a(view, i10);
                                        if (previewView != null) {
                                            i10 = C8344x.f31383U;
                                            OldSelfieOverlayView oldSelfieOverlayView = (OldSelfieOverlayView) C10881b.m43000a(view, i10);
                                            if (oldSelfieOverlayView != null) {
                                                i10 = C8344x.f31392b0;
                                                TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                                if (textView3 != null) {
                                                    i10 = C8344x.f31402g0;
                                                    TextView textView4 = (TextView) C10881b.m43000a(view, i10);
                                                    if (textView4 != null) {
                                                        return new C9756a((ConstraintLayout) view, button, camera2PreviewView, viewM43000a, textView, textView2, progressBar, pi2NavigationBar, barrier, frameLayout, previewView, oldSelfieOverlayView, textView3, textView4);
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
    public static C9756a m39094c(@NonNull LayoutInflater layoutInflater) {
        return m39095d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C9756a m39095d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31434a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39093a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36617a;
    }
}
