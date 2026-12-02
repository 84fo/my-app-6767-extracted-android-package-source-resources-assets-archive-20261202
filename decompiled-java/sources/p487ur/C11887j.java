package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C11887j implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f43580a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LinearLayout f43581b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43582c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43583d;

    public C11887j(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f43580a = linearLayout;
        this.f43581b = linearLayout2;
        this.f43582c = textView;
        this.f43583d = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11887j m46006a(@NonNull View view) {
        int i10 = C9770f.f36796r;
        LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
        if (linearLayout != null) {
            i10 = C9770f.f36798s;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36800t;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    return new C11887j((LinearLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11887j m46007c(@NonNull LayoutInflater layoutInflater) {
        return m46008d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11887j m46008d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36825k, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46006a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f43580a;
    }
}
