package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C11878a implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f43517a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f43518b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final LinearLayout f43519c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final View f43520d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final ImageView f43521e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final RecyclerView f43522f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TextInputEditText f43523g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextInputLayout f43524h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final View f43525i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextView f43526j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final LinearLayout f43527k;

    public C11878a(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull View view, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout, @NonNull View view2, @NonNull TextView textView, @NonNull LinearLayout linearLayout2) {
        this.f43517a = frameLayout;
        this.f43518b = frameLayout2;
        this.f43519c = linearLayout;
        this.f43520d = view;
        this.f43521e = imageView;
        this.f43522f = recyclerView;
        this.f43523g = textInputEditText;
        this.f43524h = textInputLayout;
        this.f43525i = view2;
        this.f43526j = textView;
        this.f43527k = linearLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11878a m45972a(@NonNull View view) {
        View viewM43000a;
        View viewM43000a2;
        int i10 = C9770f.f36788n;
        FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
        if (frameLayout != null) {
            i10 = C9770f.f36763a0;
            LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
            if (linearLayout != null && (viewM43000a = C10881b.m43000a(view, (i10 = C9770f.f36765b0))) != null) {
                i10 = C9770f.f36771e0;
                ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                if (imageView != null) {
                    i10 = C9770f.f36813z0;
                    RecyclerView recyclerView = (RecyclerView) C10881b.m43000a(view, i10);
                    if (recyclerView != null) {
                        i10 = C9770f.f36722A0;
                        TextInputEditText textInputEditText = (TextInputEditText) C10881b.m43000a(view, i10);
                        if (textInputEditText != null) {
                            i10 = C9770f.f36724B0;
                            TextInputLayout textInputLayout = (TextInputLayout) C10881b.m43000a(view, i10);
                            if (textInputLayout != null && (viewM43000a2 = C10881b.m43000a(view, (i10 = C9770f.f36730E0))) != null) {
                                i10 = C9770f.f36742K0;
                                TextView textView = (TextView) C10881b.m43000a(view, i10);
                                if (textView != null) {
                                    i10 = C9770f.f36746M0;
                                    LinearLayout linearLayout2 = (LinearLayout) C10881b.m43000a(view, i10);
                                    if (linearLayout2 != null) {
                                        return new C11878a((FrameLayout) view, frameLayout, linearLayout, viewM43000a, imageView, recyclerView, textInputEditText, textInputLayout, viewM43000a2, textView, linearLayout2);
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
    public static C11878a m45973c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36815a, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45972a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f43517a;
    }
}
