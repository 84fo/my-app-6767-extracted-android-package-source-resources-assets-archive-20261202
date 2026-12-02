package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaMaterialButton;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C11888k implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f43584a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final PersonaMaterialButton f43585b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43586c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43587d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f43588e;

    public C11888k(@NonNull LinearLayout linearLayout, @NonNull PersonaMaterialButton personaMaterialButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f43584a = linearLayout;
        this.f43585b = personaMaterialButton;
        this.f43586c = textView;
        this.f43587d = textView2;
        this.f43588e = textView3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11888k m46010a(@NonNull View view) {
        int i10 = C9770f.f36804v;
        PersonaMaterialButton personaMaterialButton = (PersonaMaterialButton) C10881b.m43000a(view, i10);
        if (personaMaterialButton != null) {
            i10 = C9770f.f36806w;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36737I;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    i10 = C9770f.f36760Y;
                    TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                    if (textView3 != null) {
                        return new C11888k((LinearLayout) view, personaMaterialButton, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11888k m46011c(@NonNull LayoutInflater layoutInflater) {
        return m46012d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11888k m46012d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36826l, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46010a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f43584a;
    }
}
