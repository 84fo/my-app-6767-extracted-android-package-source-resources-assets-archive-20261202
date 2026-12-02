package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import mq.C8344x;
import mq.C8351y;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C9761f implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36686a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f36687b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Guideline f36688c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f36689d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final Pi2NavigationBar f36690e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final RecyclerView f36691f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final PersonaMaterialButton f36692g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Guideline f36693h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f36694i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final PersonaMaterialButton f36695j;

    public C9761f(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Guideline guideline, @NonNull ConstraintLayout constraintLayout2, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull RecyclerView recyclerView, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull Guideline guideline2, @NonNull TextView textView2, @NonNull PersonaMaterialButton personaMaterialButton2) {
        this.f36686a = constraintLayout;
        this.f36687b = textView;
        this.f36688c = guideline;
        this.f36689d = constraintLayout2;
        this.f36690e = pi2NavigationBar;
        this.f36691f = recyclerView;
        this.f36692g = personaMaterialButton;
        this.f36693h = guideline2;
        this.f36694i = textView2;
        this.f36695j = personaMaterialButton2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9761f m39108a(@NonNull View view) {
        int i10 = C8344x.f31397e;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C8344x.f31412q;
            Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
            if (guideline != null) {
                i10 = C8344x.f31414s;
                ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout != null) {
                    i10 = C8344x.f31368F;
                    Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                    if (pi2NavigationBar != null) {
                        i10 = C8344x.f31378P;
                        RecyclerView recyclerView = (RecyclerView) C10881b.m43000a(view, i10);
                        if (recyclerView != null) {
                            i10 = C8344x.f31379Q;
                            PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                            if (personaMaterialButton != null) {
                                i10 = C8344x.f31386X;
                                Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                                if (guideline2 != null) {
                                    i10 = C8344x.f31392b0;
                                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                                    if (textView2 != null) {
                                        i10 = C8344x.f31400f0;
                                        PersonaMaterialButton personaMaterialButton2 = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                                        if (personaMaterialButton2 != null) {
                                            return new C9761f((ConstraintLayout) view, textView, guideline, constraintLayout, pi2NavigationBar, recyclerView, personaMaterialButton, guideline2, textView2, personaMaterialButton2);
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
    public static C9761f m39109c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31439f, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39108a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36686a;
    }
}
