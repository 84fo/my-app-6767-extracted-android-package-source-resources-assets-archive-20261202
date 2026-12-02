package br;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.button.MaterialButton;
import com.withpersona.sdk2.inquiry.shared.p054ui.dotsIndicator.Pi2DotsTabIndicator;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;
import p571xq.C12951t;
import p571xq.C12952u;

/* JADX INFO: renamed from: br.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C1392d implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f5886a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final MaterialButton f5887b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Space f5888c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final FrameLayout f5889d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final LinearLayout f5890e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final ImageView f5891f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Pi2DotsTabIndicator f5892g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final View f5893h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final MaterialButton f5894i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final View f5895j;

    /* JADX INFO: renamed from: k */
    @NonNull
    public final TextView f5896k;

    /* JADX INFO: renamed from: l */
    @NonNull
    public final ViewPager2 f5897l;

    public C1392d(@NonNull FrameLayout frameLayout, @NonNull MaterialButton materialButton, @NonNull Space space, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull Pi2DotsTabIndicator pi2DotsTabIndicator, @NonNull View view, @NonNull MaterialButton materialButton2, @NonNull View view2, @NonNull TextView textView, @NonNull ViewPager2 viewPager2) {
        this.f5886a = frameLayout;
        this.f5887b = materialButton;
        this.f5888c = space;
        this.f5889d = frameLayout2;
        this.f5890e = linearLayout;
        this.f5891f = imageView;
        this.f5892g = pi2DotsTabIndicator;
        this.f5893h = view;
        this.f5894i = materialButton2;
        this.f5895j = view2;
        this.f5896k = textView;
        this.f5897l = viewPager2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1392d m7613a(@NonNull View view) {
        View viewM43000a;
        View viewM43000a2;
        int i10 = C12951t.f47512a;
        MaterialButton materialButton = (MaterialButton) C10881b.m43000a(view, i10);
        if (materialButton != null) {
            i10 = C12951t.f47513b;
            Space space = (Space) C10881b.m43000a(view, i10);
            if (space != null) {
                i10 = C12951t.f47514c;
                FrameLayout frameLayout = (FrameLayout) C10881b.m43000a(view, i10);
                if (frameLayout != null) {
                    i10 = C12951t.f47515d;
                    LinearLayout linearLayout = (LinearLayout) C10881b.m43000a(view, i10);
                    if (linearLayout != null) {
                        i10 = C12951t.f47516e;
                        ImageView imageView = (ImageView) C10881b.m43000a(view, i10);
                        if (imageView != null) {
                            i10 = C12951t.f47520i;
                            Pi2DotsTabIndicator pi2DotsTabIndicator = (Pi2DotsTabIndicator) C10881b.m43000a(view, i10);
                            if (pi2DotsTabIndicator != null && (viewM43000a = C10881b.m43000a(view, (i10 = C12951t.f47522k))) != null) {
                                i10 = C12951t.f47534w;
                                MaterialButton materialButton2 = (MaterialButton) C10881b.m43000a(view, i10);
                                if (materialButton2 != null && (viewM43000a2 = C10881b.m43000a(view, (i10 = C12951t.f47536y))) != null) {
                                    i10 = C12951t.f47537z;
                                    TextView textView = (TextView) C10881b.m43000a(view, i10);
                                    if (textView != null) {
                                        i10 = C12951t.f47511A;
                                        ViewPager2 viewPager2 = (ViewPager2) C10881b.m43000a(view, i10);
                                        if (viewPager2 != null) {
                                            return new C1392d((FrameLayout) view, materialButton, space, frameLayout, linearLayout, imageView, pi2DotsTabIndicator, viewM43000a, materialButton2, viewM43000a2, textView, viewPager2);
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
    public static C1392d m7614c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12952u.f47541d, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m7613a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f5886a;
    }
}
