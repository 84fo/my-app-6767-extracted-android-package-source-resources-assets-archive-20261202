package p420rh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import bh.C1291n0;
import bh.C1294o0;
import com.roblox.client.components.RbxButton;
import com.roblox.client.components.RbxTextView;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: rh.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10722b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f39754a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f39755b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f39756c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final RbxTextView f39757d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final RbxButton f39758e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final RbxButton f39759f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final RbxButton f39760g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final RbxTextView f39761h;

    public C10722b(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RbxTextView rbxTextView, @NonNull RbxButton rbxButton, @NonNull RbxButton rbxButton2, @NonNull RbxButton rbxButton3, @NonNull RbxTextView rbxTextView2) {
        this.f39754a = linearLayout;
        this.f39755b = textView;
        this.f39756c = textView2;
        this.f39757d = rbxTextView;
        this.f39758e = rbxButton;
        this.f39759f = rbxButton2;
        this.f39760g = rbxButton3;
        this.f39761h = rbxTextView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10722b m42208a(@NonNull View view) {
        int i10 = C1291n0.f5287l;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C1291n0.f5289m;
            TextView textView2 = (TextView) C10881b.m43000a(view, i10);
            if (textView2 != null) {
                i10 = C1291n0.f5291n;
                RbxTextView rbxTextView = (RbxTextView) C10881b.m43000a(view, i10);
                if (rbxTextView != null) {
                    i10 = C1291n0.f5293o;
                    RbxButton rbxButton = (RbxButton) C10881b.m43000a(view, i10);
                    if (rbxButton != null) {
                        i10 = C1291n0.f5295p;
                        RbxButton rbxButton2 = (RbxButton) C10881b.m43000a(view, i10);
                        if (rbxButton2 != null) {
                            i10 = C1291n0.f5297q;
                            RbxButton rbxButton3 = (RbxButton) C10881b.m43000a(view, i10);
                            if (rbxButton3 != null) {
                                i10 = C1291n0.f5272d0;
                                RbxTextView rbxTextView2 = (RbxTextView) C10881b.m43000a(view, i10);
                                if (rbxTextView2 != null) {
                                    return new C10722b((LinearLayout) view, textView, textView2, rbxTextView, rbxButton, rbxButton2, rbxButton3, rbxTextView2);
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
    public static C10722b m42209c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C1294o0.f5333g, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m42208a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f39754a;
    }
}
