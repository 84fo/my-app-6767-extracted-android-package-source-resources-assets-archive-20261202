package bh;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC0220a;
import cm.EnumC1675a;
import com.roblox.client.AbstractActivityC2931a;
import com.roblox.client.AbstractActivityC2942b;
import lk.C7600e;
import p121f4.ActivityC4929v;
import p121f4.DialogInterfaceOnCancelListenerC4915o;
import p340ok.C9721q;
import p479ui.C11704c;
import pk.C10059b;
import pk.C10060c;

/* JADX INFO: renamed from: bh.y0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1324y0 extends DialogInterfaceOnCancelListenerC4915o implements C7600e.b {

    /* JADX INFO: renamed from: F0 */
    public C7600e f5666F0;

    /* JADX INFO: renamed from: v0 */
    public final String f5668v0 = "dialogHeight";

    /* JADX INFO: renamed from: w0 */
    public final String f5669w0 = "dialogWidth";

    /* JADX INFO: renamed from: x0 */
    public final String f5670x0 = "dialogGravity";

    /* JADX INFO: renamed from: y0 */
    public final String f5671y0 = "dialogOffsetY";

    /* JADX INFO: renamed from: z0 */
    public final String f5672z0 = "dialogOffsetX";

    /* JADX INFO: renamed from: A0 */
    public int f5661A0 = 0;

    /* JADX INFO: renamed from: B0 */
    public int f5662B0 = 0;

    /* JADX INFO: renamed from: C0 */
    public int f5663C0 = 0;

    /* JADX INFO: renamed from: D0 */
    public int f5664D0 = 0;

    /* JADX INFO: renamed from: E0 */
    public int f5665E0 = 0;

    /* JADX INFO: renamed from: G0 */
    public C11704c f5667G0 = mo6940w2();

    /* JADX INFO: renamed from: bh.y0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5673a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f5673a = iArr;
            try {
                iArr[EnumC1675a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5673a[EnumC1675a.CLASSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5673a[EnumC1675a.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        Bundle bundleM23527t = m23527t();
        if (bundleM23527t != null) {
            this.f5661A0 = bundleM23527t.getInt("dialogHeight", 0);
            this.f5662B0 = bundleM23527t.getInt("dialogWidth", 0);
            this.f5663C0 = bundleM23527t.getInt("dialogGravity", 0);
            this.f5664D0 = bundleM23527t.getInt("dialogOffsetY", 0);
            this.f5665E0 = bundleM23527t.getInt("dialogOffsetX", 0);
        }
    }

    /* JADX INFO: renamed from: T */
    public void mo6934T(int i10) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p instanceof AbstractActivityC2942b) {
            ((AbstractActivityC2942b) activityC4929vM23516p).m15330T(i10);
        }
    }

    /* JADX INFO: renamed from: V */
    public void mo6935V(String str) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p instanceof AbstractActivityC2942b) {
            ((AbstractActivityC2942b) activityC4929vM23516p).m15331V(str);
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        super.mo6836d1();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NonNull View view, Bundle bundle) {
        super.mo6936e1(view, bundle);
        C7600e c7600e = new C7600e(this);
        this.f5666F0 = c7600e;
        c7600e.m31488b(m23504k0());
    }

    @Override // lk.C7600e.b
    /* JADX INFO: renamed from: g0 */
    public void mo6937g0(EnumC1675a enumC1675a) {
        int color;
        C9721q.m38942b("rbx.theme", getClass().getSimpleName() + ".onThemeChanged() " + enumC1675a);
        if (this.f5667G0 != null) {
            int i10 = a.f5673a[enumC1675a.ordinal()];
            if (i10 != 1) {
                color = i10 != 2 ? m23471S().getColor(C1282k0.f5188g) : m23471S().getColor(C1282k0.f5182a);
            } else {
                color = m23471S().getColor(C1282k0.f5194m);
            }
            this.f5667G0.m45364l(color);
        }
    }

    /* JADX INFO: renamed from: u2 */
    public boolean mo6938u2() {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p instanceof AbstractActivityC2931a) {
            return ((AbstractActivityC2931a) activityC4929vM23516p).m15188N1();
        }
        C9721q.m38951k("roblox.app", "The activity containing this fragment must be of type RobloxActivity!");
        return false;
    }

    /* JADX INFO: renamed from: v2 */
    public synchronized void m6939v2(CharSequence charSequence) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p == null) {
            return;
        }
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = new DialogInterfaceC0220a.a(activityC4929vM23516p).m784a();
        TextView textView = new TextView(activityC4929vM23516p);
        String string = activityC4929vM23516p.getString(C1303r0.f5429W);
        int iIndexOf = charSequence.toString().indexOf(string);
        C10059b.m40153b(textView, charSequence.toString(), new C10060c(activityC4929vM23516p, null, string, iIndexOf, iIndexOf + string.length()));
        textView.setTextSize(20.0f);
        textView.setEllipsize(null);
        dialogInterfaceC0220aM784a.m783w(textView, 150, 100, 150, 100);
        dialogInterfaceC0220aM784a.setCanceledOnTouchOutside(true);
        try {
            dialogInterfaceC0220aM784a.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* JADX INFO: renamed from: w2 */
    public C11704c mo6940w2() {
        return null;
    }

    /* JADX INFO: renamed from: x2 */
    public View m6941x2(LayoutInflater layoutInflater, View view) {
        C11704c c11704c = this.f5667G0;
        if (c11704c == null) {
            return view;
        }
        View viewM45362j = c11704c.m45362j(layoutInflater, this);
        this.f5667G0.m45359g().addView(view);
        return viewM45362j;
    }

    /* JADX INFO: renamed from: y2 */
    public void m6942y2(int i10, int i11) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p instanceof AbstractActivityC2942b) {
            ((AbstractActivityC2942b) activityC4929vM23516p).m15328K1(i10, i11);
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        super.mo6943z0(bundle);
        Dialog dialogM23413h2 = m23413h2();
        if (dialogM23413h2 != null) {
            Window window = dialogM23413h2.getWindow();
            if (window != null) {
                int i10 = this.f5661A0;
                if (i10 != 0) {
                    int i11 = this.f5662B0;
                    if (i11 == 0) {
                        i11 = -2;
                    }
                    window.setLayout(i11, i10);
                }
                window.setGravity(this.f5663C0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.y = this.f5664D0;
                attributes.x = this.f5665E0;
                window.setAttributes(attributes);
            }
            dialogM23413h2.setCanceledOnTouchOutside(true);
        }
    }

    /* JADX INFO: renamed from: z2 */
    public void m6944z2(String str, int i10) {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p instanceof AbstractActivityC2942b) {
            ((AbstractActivityC2942b) activityC4929vM23516p).m15329L1(str, i10);
        }
    }
}
