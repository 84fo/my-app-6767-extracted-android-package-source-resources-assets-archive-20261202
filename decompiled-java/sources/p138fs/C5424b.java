package p138fs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.steps.p055ui.view.SignatureView;
import es.C4647w1;
import es.C4655x1;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: fs.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C5424b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f21306a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f21307b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Button f21308c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ImageView f21309d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final Flow f21310e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final Button f21311f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final View f21312g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final SignatureView f21313h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f21314i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f21315j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final ConstraintLayout f21316k;

    public C5424b(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull Button button, @NonNull ImageView imageView, @NonNull Flow flow, @NonNull Button button2, @NonNull View view, @NonNull SignatureView signatureView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout) {
        this.f21306a = frameLayout;
        this.f21307b = frameLayout2;
        this.f21308c = button;
        this.f21309d = imageView;
        this.f21310e = flow;
        this.f21311f = button2;
        this.f21312g = view;
        this.f21313h = signatureView;
        this.f21314i = textView;
        this.f21315j = textView2;
        this.f21316k = constraintLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C5424b m24806a(@NonNull View view) {
        View viewM43000a;
        int i10 = C4647w1.f18753a;
        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
        if (frameLayout != null) {
            i10 = C4647w1.f18754b;
            Button button = (Button) C10881b.m43000a(view, i10);
            if (button != null) {
                i10 = C4647w1.f18755c;
                ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                if (imageView != null) {
                    i10 = C4647w1.f18757e;
                    Flow flow = (Flow) C10881b.m43000a(view, i10);
                    if (flow != null) {
                        i10 = C4647w1.f18768p;
                        Button button2 = (Button) C10881b.m43000a(view, i10);
                        if (button2 != null && (viewM43000a = C10881b.m43000a(view, (i10 = C4647w1.f18769q))) != null) {
                            i10 = C4647w1.f18770r;
                            SignatureView signatureView = (SignatureView) C10881b.m43000a(view, i10);
                            if (signatureView != null) {
                                i10 = C4647w1.f18771s;
                                TextView textView = (TextView) C10881b.m43000a(view, i10);
                                if (textView != null) {
                                    i10 = C4647w1.f18772t;
                                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                    if (textView2 != null) {
                                        i10 = C4647w1.f18773u;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                                        if (constraintLayout != null) {
                                            return new C5424b((FrameLayout) view, frameLayout, button, imageView, flow, button2, viewM43000a, signatureView, textView, textView2, constraintLayout);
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
    public static C5424b m24807c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C4655x1.f18812b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m24806a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f21306a;
    }
}
