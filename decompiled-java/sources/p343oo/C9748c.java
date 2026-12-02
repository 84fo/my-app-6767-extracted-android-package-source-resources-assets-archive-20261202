package p343oo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import no.C8832c3;
import no.C8837d3;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oo.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C9748c implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f36587a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f36588b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Guideline f36589c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f36590d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final Guideline f36591e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final Pi2NavigationBar f36592f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final RecyclerView f36593g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Guideline f36594h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final PersonaMaterialButton f36595i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f36596j;

    public C9748c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull Guideline guideline, @NonNull TextView textView2, @NonNull Guideline guideline2, @NonNull Pi2NavigationBar pi2NavigationBar, @NonNull RecyclerView recyclerView, @NonNull Guideline guideline3, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull TextView textView3) {
        this.f36587a = coordinatorLayout;
        this.f36588b = textView;
        this.f36589c = guideline;
        this.f36590d = textView2;
        this.f36591e = guideline2;
        this.f36592f = pi2NavigationBar;
        this.f36593g = recyclerView;
        this.f36594h = guideline3;
        this.f36595i = personaMaterialButton;
        this.f36596j = textView3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9748c m39070a(@NonNull View view) {
        int i10 = C8832c3.f33646c;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C8832c3.f33647d;
            Guideline guideline = (Guideline) C10881b.m43000a(view, i10);
            if (guideline != null) {
                i10 = C8832c3.f33652i;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    i10 = C8832c3.f33653j;
                    Guideline guideline2 = (Guideline) C10881b.m43000a(view, i10);
                    if (guideline2 != null) {
                        i10 = C8832c3.f33658o;
                        Pi2NavigationBar pi2NavigationBar = (Pi2NavigationBar) C10881b.m43000a(view, i10);
                        if (pi2NavigationBar != null) {
                            i10 = C8832c3.f33661r;
                            RecyclerView recyclerView = (RecyclerView) C10881b.m43000a(view, i10);
                            if (recyclerView != null) {
                                i10 = C8832c3.f33662s;
                                Guideline guideline3 = (Guideline) C10881b.m43000a(view, i10);
                                if (guideline3 != null) {
                                    i10 = C8832c3.f33663t;
                                    PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
                                    if (personaMaterialButton != null) {
                                        i10 = C8832c3.f33664u;
                                        TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                                        if (textView3 != null) {
                                            return new C9748c((CoordinatorLayout) view, textView, guideline, textView2, guideline2, pi2NavigationBar, recyclerView, guideline3, personaMaterialButton, textView3);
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
    public static C9748c m39071c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8837d3.f33674b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39070a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f36587a;
    }
}
