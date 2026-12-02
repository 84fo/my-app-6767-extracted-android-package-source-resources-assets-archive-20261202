package com.roblox.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import bh.C1276i0;
import bh.C1282k0;
import bh.C1288m0;
import bh.C1291n0;
import cm.EnumC1675a;
import lk.C7600e;
import lk.C7601f;
import lk.InterfaceC7598c;
import p309nh.C8720e;
import p309nh.C8724i;
import p340ok.C9721q;
import p536wl.AndroidColorToken;
import p536wl.C12617b;
import p536wl.InterfaceC12618c;

/* JADX INFO: loaded from: classes2.dex */
public class RobloxToolbar extends Toolbar implements C7600e.b {

    /* JADX INFO: renamed from: T */
    public TextView f11642T;

    /* JADX INFO: renamed from: U */
    public TextView f11643U;

    /* JADX INFO: renamed from: V */
    public ImageButton f11644V;

    /* JADX INFO: renamed from: W */
    public ImageButton f11645W;

    /* JADX INFO: renamed from: a0 */
    public Integer f11646a0;

    /* JADX INFO: renamed from: b0 */
    public Integer f11647b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC2950d f11648c0;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC2952f f11649d0;

    /* JADX INFO: renamed from: e0 */
    public C2953g f11650e0;

    /* JADX INFO: renamed from: f0 */
    public C2951e f11651f0;

    /* JADX INFO: renamed from: g0 */
    public InterfaceC2950d f11652g0;

    /* JADX INFO: renamed from: h0 */
    public EnumC1675a f11653h0;

    /* JADX INFO: renamed from: i0 */
    public InterfaceC7598c f11654i0;

    /* JADX INFO: renamed from: j0 */
    public InterfaceC12618c f11655j0;

    /* JADX INFO: renamed from: k0 */
    public C8724i f11656k0;

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$a */
    public static /* synthetic */ class C2947a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11657a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f11657a = iArr;
            try {
                iArr[EnumC1675a.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11657a[EnumC1675a.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$b */
    public static class C2948b implements InterfaceC2950d {
        @Override // com.roblox.client.components.RobloxToolbar.InterfaceC2950d
        /* JADX INFO: renamed from: a */
        public int mo15430a(EnumC1675a enumC1675a) {
            int i10 = C2947a.f11657a[enumC1675a.ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? C1288m0.f5224n : C1288m0.f5226p;
            }
            return C1288m0.f5225o;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$c */
    public static class C2949c implements InterfaceC2950d {
        @Override // com.roblox.client.components.RobloxToolbar.InterfaceC2950d
        /* JADX INFO: renamed from: a */
        public int mo15430a(EnumC1675a enumC1675a) {
            int i10 = C2947a.f11657a[enumC1675a.ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? C1288m0.f5227q : C1288m0.f5229s;
            }
            return C1288m0.f5228r;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$d */
    public interface InterfaceC2950d {
        /* JADX INFO: renamed from: a */
        int mo15430a(EnumC1675a enumC1675a);
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$e */
    public static class C2951e {
        /* JADX INFO: renamed from: a */
        public String m15431a(EnumC1675a enumC1675a) {
            int i10 = C2947a.f11657a[enumC1675a.ordinal()];
            return (i10 == 1 || i10 == 2) ? "BuilderSans-Medium.otf" : "SourceSansPro-Regular.ttf";
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$f */
    public interface InterfaceC2952f {
        /* JADX INFO: renamed from: a */
        int mo15432a(EnumC1675a enumC1675a);

        /* JADX INFO: renamed from: b */
        int mo15433b(EnumC1675a enumC1675a);
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$g */
    public static class C2953g {
        /* JADX INFO: renamed from: a */
        public String m15434a(EnumC1675a enumC1675a) {
            int i10 = C2947a.f11657a[enumC1675a.ordinal()];
            return (i10 == 1 || i10 == 2) ? "BuilderSans-Bold.otf" : "SourceSansPro-Semibold.ttf";
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.components.RobloxToolbar$h */
    public static class C2954h implements InterfaceC2952f {
        @Override // com.roblox.client.components.RobloxToolbar.InterfaceC2952f
        /* JADX INFO: renamed from: a */
        public int mo15432a(EnumC1675a enumC1675a) {
            int i10 = C2947a.f11657a[enumC1675a.ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? C1282k0.f5182a : C1282k0.f5194m;
            }
            return C1282k0.f5188g;
        }

        @Override // com.roblox.client.components.RobloxToolbar.InterfaceC2952f
        /* JADX INFO: renamed from: b */
        public int mo15433b(EnumC1675a enumC1675a) {
            return C2947a.f11657a[enumC1675a.ordinal()] != 2 ? C1282k0.f5196o : C1282k0.f5188g;
        }
    }

    public RobloxToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11646a0 = null;
        this.f11647b0 = null;
        this.f11655j0 = C12617b.tokens;
        m15417X();
    }

    /* JADX INFO: renamed from: X */
    private void m15417X() {
        this.f11654i0 = new C7601f();
        this.f11648c0 = new C2948b();
        this.f11649d0 = new C2954h();
        this.f11650e0 = new C2953g();
        this.f11651f0 = new C2951e();
        this.f11652g0 = new C2949c();
    }

    private String getSubTitleFont() {
        return this.f11651f0.m15431a(this.f11654i0.getTheme());
    }

    private String getTitleFont() {
        return this.f11650e0.m15434a(this.f11654i0.getTheme());
    }

    /* JADX INFO: renamed from: U */
    public final void m15418U() {
        ImageButton imageButton = new ImageButton(getContext(), null, C1276i0.f5176a);
        this.f11644V = imageButton;
        imageButton.setVisibility(8);
        Toolbar.C0283g c0283g = new Toolbar.C0283g(-2, -2);
        c0283g.f25686a = 8388613;
        addView(this.f11644V, c0283g);
    }

    /* JADX INFO: renamed from: V */
    public final int m15419V(EnumC1675a enumC1675a) {
        if (enumC1675a == null) {
            enumC1675a = this.f11654i0.getTheme();
        }
        return this.f11652g0.mo15430a(enumC1675a);
    }

    /* JADX INFO: renamed from: W */
    public final int m15420W(EnumC1675a enumC1675a) {
        if (enumC1675a == null) {
            enumC1675a = this.f11654i0.getTheme();
        }
        return this.f11648c0.mo15430a(enumC1675a);
    }

    /* JADX INFO: renamed from: Y */
    public final void m15421Y() {
        if (this.f11645W == null) {
            this.f11645W = (ImageButton) findViewById(C1291n0.f5296p0);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m15422Z() {
        if (this.f11644V == null) {
            ImageButton imageButton = (ImageButton) findViewById(C1291n0.f5298q0);
            this.f11644V = imageButton;
            if (imageButton == null) {
                m15418U();
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m15423a0() {
        if (this.f11643U == null) {
            TextView textView = (TextView) findViewById(C1291n0.f5300r0);
            this.f11643U = textView;
            textView.setVisibility(0);
            Integer num = this.f11647b0;
            if (num != null) {
                this.f11643U.setTextColor(num.intValue());
            }
            m15426d0(this.f11643U, getSubTitleFont());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m15424b0() {
        if (this.f11642T == null) {
            TextView textView = (TextView) findViewById(C1291n0.f5302s0);
            this.f11642T = textView;
            textView.setVisibility(0);
            Integer num = this.f11646a0;
            if (num != null) {
                this.f11642T.setTextColor(num.intValue());
            }
            m15426d0(this.f11642T, getTitleFont());
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m15425c0() {
        setBackgroundColor(getBackgroundColor());
    }

    /* JADX INFO: renamed from: d0 */
    public final void m15426d0(TextView textView, String str) {
        if (textView == null || C8720e.m35733f(textView, str, getContext())) {
            return;
        }
        C8720e.m35731d(textView, getContext(), str);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m15427e0(boolean z10) {
        this.f11644V.setImageResource(m15419V(this.f11653h0));
        this.f11644V.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m15428f0(boolean z10) {
        ImageButton imageButton = this.f11645W;
        if (imageButton != null) {
            if (!z10) {
                imageButton.setVisibility(8);
            } else {
                imageButton.setImageResource(m15420W(this.f11653h0));
                this.f11645W.setVisibility(0);
            }
        }
    }

    @Override // lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        if (enumC1675a == this.f11653h0) {
            return;
        }
        this.f11653h0 = enumC1675a;
        int backgroundColor = getBackgroundColor();
        int foregroundColor = getForegroundColor();
        setBackgroundColor(backgroundColor);
        setTitleTextColor(foregroundColor);
        setSubtitleTextColor(foregroundColor);
        m15426d0(this.f11642T, getTitleFont());
        m15426d0(this.f11643U, getSubTitleFont());
        ImageButton imageButton = this.f11645W;
        m15428f0(imageButton != null && imageButton.getVisibility() == 0);
        ImageButton imageButton2 = this.f11644V;
        if (imageButton2 == null || imageButton2.getVisibility() != 0) {
            return;
        }
        m15427e0(true);
    }

    public int getBackgroundColor() {
        if (this.f11655j0.mo48255c()) {
            EnumC1675a theme = this.f11654i0.getTheme();
            AndroidColorToken androidColorTokenMo48254b = this.f11655j0.mo48254b("Common.NavigationBar");
            if (androidColorTokenMo48254b != null) {
                int iM48251c = androidColorTokenMo48254b.m48251c(theme);
                C9721q.m38948h("rbx.theme", "RobloxToolbar: using token color for Common.NavigationBar theme=" + theme + " argb=" + Integer.toHexString(iM48251c));
                return iM48251c;
            }
            C9721q.m38951k("rbx.theme", "RobloxToolbar: token key not found: Common.NavigationBar, falling back to resource color");
        }
        return getResources().getColor(this.f11649d0.mo15432a(this.f11654i0.getTheme()));
    }

    public int getForegroundColor() {
        return getResources().getColor(this.f11649d0.mo15433b(this.f11654i0.getTheme()));
    }

    /* JADX INFO: renamed from: h0 */
    public void m15429h0(View.OnClickListener onClickListener) {
        m15422Z();
        if (this.f11644V != null) {
            m1147K(0, getContentInsetEnd());
            m1146J(0, getContentInsetRight());
            setContentInsetStartWithNavigation(0);
        }
        m15427e0(onClickListener != null);
        this.f11644V.setOnClickListener(onClickListener);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8724i c8724i = new C8724i(this.f11655j0, new Runnable() { // from class: nh.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f33246a.m15425c0();
            }
        });
        this.f11656k0 = c8724i;
        c8724i.m35751b();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8724i c8724i = this.f11656k0;
        if (c8724i != null) {
            c8724i.m35752c();
            this.f11656k0 = null;
        }
    }

    public void setCloseButtonGravity(int i10) {
        m15422Z();
        ImageButton imageButton = this.f11644V;
        if (imageButton != null) {
            Toolbar.C0283g c0283g = (Toolbar.C0283g) imageButton.getLayoutParams();
            if (c0283g != null) {
                c0283g.f25686a = i10;
                this.f11644V.setLayoutParams(c0283g);
            } else {
                Toolbar.C0283g c0283g2 = new Toolbar.C0283g(-2, -2);
                c0283g2.f25686a = i10;
                this.f11644V.setLayoutParams(c0283g2);
            }
        }
    }

    public void setDesignFoundations(InterfaceC12618c interfaceC12618c) {
        this.f11655j0 = interfaceC12618c;
    }

    public void setIconDelegate(InterfaceC2950d interfaceC2950d) {
        this.f11648c0 = interfaceC2950d;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m15421Y();
        ImageButton imageButton = this.f11645W;
        if (imageButton != null) {
            imageButton.setOnClickListener(onClickListener);
            m15428f0(onClickListener != null);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        m15423a0();
        this.f11643U.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i10) {
        this.f11647b0 = Integer.valueOf(i10);
        TextView textView = this.f11643U;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    public void setThemeChooser(InterfaceC7598c interfaceC7598c) {
        this.f11654i0 = interfaceC7598c;
    }

    public void setThemeColorDelegate(InterfaceC2952f interfaceC2952f) {
        this.f11649d0 = interfaceC2952f;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i10) {
        m15424b0();
        this.f11642T.setText(i10);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(int i10) {
        this.f11646a0 = Integer.valueOf(i10);
        TextView textView = this.f11642T;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
        m15424b0();
        this.f11642T.setText(charSequence);
    }
}
