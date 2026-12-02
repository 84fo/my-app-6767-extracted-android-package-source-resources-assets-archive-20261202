package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import bd.C1189d;
import bd.C1203r;
import com.google.android.material.internal.CheckableImageButton;
import id.C6502g;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p121f4.AbstractC4926t0;
import p121f4.DialogInterfaceOnCancelListenerC4915o;
import p129fd.C5154b;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6836e;
import p217jc.C6837f;
import p217jc.C6839h;
import p217jc.C6840i;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p528wc.ViewOnTouchListenerC12568a;

/* JADX INFO: renamed from: com.google.android.material.datepicker.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C2663k<S> extends DialogInterfaceOnCancelListenerC4915o {

    /* JADX INFO: renamed from: Z0 */
    public static final Object f10169Z0 = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: a1 */
    public static final Object f10170a1 = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: b1 */
    public static final Object f10171b1 = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: A0 */
    public InterfaceC2656d<S> f10172A0;

    /* JADX INFO: renamed from: B0 */
    public AbstractC2670r<S> f10173B0;

    /* JADX INFO: renamed from: C0 */
    public C2653a f10174C0;

    /* JADX INFO: renamed from: D0 */
    public AbstractC2659g f10175D0;

    /* JADX INFO: renamed from: E0 */
    public C2661i<S> f10176E0;

    /* JADX INFO: renamed from: F0 */
    public int f10177F0;

    /* JADX INFO: renamed from: G0 */
    public CharSequence f10178G0;

    /* JADX INFO: renamed from: H0 */
    public boolean f10179H0;

    /* JADX INFO: renamed from: I0 */
    public int f10180I0;

    /* JADX INFO: renamed from: J0 */
    public int f10181J0;

    /* JADX INFO: renamed from: K0 */
    public CharSequence f10182K0;

    /* JADX INFO: renamed from: L0 */
    public int f10183L0;

    /* JADX INFO: renamed from: M0 */
    public CharSequence f10184M0;

    /* JADX INFO: renamed from: N0 */
    public int f10185N0;

    /* JADX INFO: renamed from: O0 */
    public CharSequence f10186O0;

    /* JADX INFO: renamed from: P0 */
    public int f10187P0;

    /* JADX INFO: renamed from: Q0 */
    public CharSequence f10188Q0;

    /* JADX INFO: renamed from: R0 */
    public TextView f10189R0;

    /* JADX INFO: renamed from: S0 */
    public TextView f10190S0;

    /* JADX INFO: renamed from: T0 */
    public CheckableImageButton f10191T0;

    /* JADX INFO: renamed from: U0 */
    public C6502g f10192U0;

    /* JADX INFO: renamed from: V0 */
    public Button f10193V0;

    /* JADX INFO: renamed from: W0 */
    public boolean f10194W0;

    /* JADX INFO: renamed from: X0 */
    public CharSequence f10195X0;

    /* JADX INFO: renamed from: Y0 */
    public CharSequence f10196Y0;

    /* JADX INFO: renamed from: v0 */
    public final LinkedHashSet<InterfaceC2664l<? super S>> f10197v0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: w0 */
    public final LinkedHashSet<View.OnClickListener> f10198w0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: x0 */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f10199x0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: y0 */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f10200y0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: z0 */
    public int f10201z0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.k$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C2663k.this.f10197v0.iterator();
            while (it.hasNext()) {
                ((InterfaceC2664l) it.next()).m13036a(C2663k.this.m13027G2());
            }
            C2663k.this.mo12564e2();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.k$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C2663k.this.f10198w0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C2663k.this.mo12564e2();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.k$c */
    public class c implements InterfaceC0419y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f10204a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f10205b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f10206c;

        public c(int i10, View view, int i11) {
            this.f10204a = i10;
            this.f10205b = view;
            this.f10206c = i11;
        }

        @Override // androidx.core.view.InterfaceC0419y
        /* JADX INFO: renamed from: J */
        public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
            int i10 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top;
            if (this.f10204a >= 0) {
                this.f10205b.getLayoutParams().height = this.f10204a + i10;
                View view2 = this.f10205b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f10205b;
            view3.setPadding(view3.getPaddingLeft(), this.f10206c + i10, this.f10205b.getPaddingRight(), this.f10205b.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.k$d */
    public class d extends AbstractC2669q<S> {
        public d() {
        }

        @Override // com.google.android.material.datepicker.AbstractC2669q
        /* JADX INFO: renamed from: a */
        public void mo13035a(S s8) {
            C2663k c2663k = C2663k.this;
            c2663k.m13032O2(c2663k.m13026E2());
            C2663k.this.f10193V0.setEnabled(C2663k.this.m13012B2().m12958O2());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B2 */
    public InterfaceC2656d<S> m13012B2() {
        if (this.f10172A0 == null) {
            this.f10172A0 = (InterfaceC2656d) m23527t().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f10172A0;
    }

    /* JADX INFO: renamed from: C2 */
    public static CharSequence m13013C2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* JADX INFO: renamed from: F2 */
    public static int m13014F2(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C6835d.f26361P);
        int i10 = C2666n.m13040p().f10216d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C6835d.f26363R) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(C6835d.f26366U));
    }

    /* JADX INFO: renamed from: J2 */
    public static boolean m13015J2(@NonNull Context context) {
        return m13017M2(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: renamed from: L2 */
    public static boolean m13016L2(@NonNull Context context) {
        return m13017M2(context, C6833b.f26293S);
    }

    /* JADX INFO: renamed from: M2 */
    public static boolean m13017M2(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C5154b.m24052d(context, C6833b.f26335z, C2661i.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    /* JADX INFO: renamed from: u2 */
    public static /* synthetic */ void m13018u2(C2663k c2663k, View view) {
        c2663k.f10193V0.setEnabled(c2663k.m13012B2().m12958O2());
        c2663k.f10191T0.toggle();
        c2663k.f10180I0 = c2663k.f10180I0 == 1 ? 0 : 1;
        c2663k.m13034Q2(c2663k.f10191T0);
        c2663k.m13031N2();
    }

    @NonNull
    /* JADX INFO: renamed from: z2 */
    public static Drawable m13023z2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C6936a.m29095b(context, C6836e.f26414e));
        stateListDrawable.addState(new int[0], C6936a.m29095b(context, C6836e.f26415f));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m13024A2(Window window) {
        if (this.f10194W0) {
            return;
        }
        View viewFindViewById = m23453J1().findViewById(C6837f.f26454i);
        C1189d.m6538a(window, true, C1203r.m6598e(viewFindViewById), null);
        C0400o0.m2222A0(viewFindViewById, new c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f10194W0 = true;
    }

    /* JADX INFO: renamed from: D2 */
    public final String m13025D2() {
        return m13012B2().m12956O0(m23451I1());
    }

    /* JADX INFO: renamed from: E2 */
    public String m13026E2() {
        return m13012B2().m12957O1(mo17065v());
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public final void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        if (bundle == null) {
            bundle = m23527t();
        }
        this.f10201z0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f10172A0 = (InterfaceC2656d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f10174C0 = (C2653a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f10175D0 = (AbstractC2659g) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f10177F0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f10178G0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f10180I0 = bundle.getInt("INPUT_MODE_KEY");
        this.f10181J0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f10182K0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f10183L0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f10184M0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f10185N0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f10186O0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f10187P0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f10188Q0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f10178G0;
        if (text == null) {
            text = m23451I1().getResources().getText(this.f10177F0);
        }
        this.f10195X0 = text;
        this.f10196Y0 = m13013C2(text);
    }

    /* JADX INFO: renamed from: G2 */
    public final S m13027G2() {
        return m13012B2().m12962d3();
    }

    /* JADX INFO: renamed from: H2 */
    public final int m13028H2(Context context) {
        int i10 = this.f10201z0;
        return i10 != 0 ? i10 : m13012B2().m12959U0(context);
    }

    /* JADX INFO: renamed from: I2 */
    public final void m13029I2(Context context) {
        this.f10191T0.setTag(f10171b1);
        this.f10191T0.setImageDrawable(m13023z2(context));
        this.f10191T0.setChecked(this.f10180I0 != 0);
        C0400o0.m2283m0(this.f10191T0, null);
        m13034Q2(this.f10191T0);
        this.f10191T0.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2663k.m13018u2(this.f10168a, view);
            }
        });
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NonNull
    /* JADX INFO: renamed from: J0 */
    public final View mo6840J0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f10179H0 ? C6839h.f26497w : C6839h.f26496v, viewGroup);
        Context context = viewInflate.getContext();
        AbstractC2659g abstractC2659g = this.f10175D0;
        if (abstractC2659g != null) {
            abstractC2659g.m12984n(context);
        }
        if (this.f10179H0) {
            viewInflate.findViewById(C6837f.f26471z).setLayoutParams(new LinearLayout.LayoutParams(m13014F2(context), -2));
        } else {
            viewInflate.findViewById(C6837f.f26423A).setLayoutParams(new LinearLayout.LayoutParams(m13014F2(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(C6837f.f26429G);
        this.f10190S0 = textView;
        C0400o0.m2287o0(textView, 1);
        this.f10191T0 = (CheckableImageButton) viewInflate.findViewById(C6837f.f26430H);
        this.f10189R0 = (TextView) viewInflate.findViewById(C6837f.f26431I);
        m13029I2(context);
        this.f10193V0 = (Button) viewInflate.findViewById(C6837f.f26449d);
        if (m13012B2().m12958O2()) {
            this.f10193V0.setEnabled(true);
        } else {
            this.f10193V0.setEnabled(false);
        }
        this.f10193V0.setTag(f10169Z0);
        CharSequence charSequence = this.f10182K0;
        if (charSequence != null) {
            this.f10193V0.setText(charSequence);
        } else {
            int i10 = this.f10181J0;
            if (i10 != 0) {
                this.f10193V0.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f10184M0;
        if (charSequence2 != null) {
            this.f10193V0.setContentDescription(charSequence2);
        } else if (this.f10183L0 != 0) {
            this.f10193V0.setContentDescription(mo17065v().getResources().getText(this.f10183L0));
        }
        this.f10193V0.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(C6837f.f26446a);
        button.setTag(f10170a1);
        CharSequence charSequence3 = this.f10186O0;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f10185N0;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f10188Q0;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f10187P0 != 0) {
            button.setContentDescription(mo17065v().getResources().getText(this.f10187P0));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    /* JADX INFO: renamed from: K2 */
    public final boolean m13030K2() {
        return m23471S().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: N2 */
    public final void m13031N2() {
        int iM13028H2 = m13028H2(m23451I1());
        C2665m c2665mM12996t2 = C2661i.m12996t2(m13012B2(), iM13028H2, this.f10174C0, this.f10175D0);
        this.f10176E0 = c2665mM12996t2;
        if (this.f10180I0 == 1) {
            c2665mM12996t2 = C2665m.m13037d2(m13012B2(), iM13028H2, this.f10174C0);
        }
        this.f10173B0 = c2665mM12996t2;
        m13033P2();
        m13032O2(m13026E2());
        AbstractC4926t0 abstractC4926t0M23348r = m23530u().m23348r();
        abstractC4926t0M23348r.m23605n(C6837f.f26471z, this.f10173B0);
        abstractC4926t0M23348r.mo23081i();
        this.f10173B0.mo12998b2(new d());
    }

    /* JADX INFO: renamed from: O2 */
    public void m13032O2(String str) {
        this.f10190S0.setContentDescription(m13025D2());
        this.f10190S0.setText(str);
    }

    /* JADX INFO: renamed from: P2 */
    public final void m13033P2() {
        this.f10189R0.setText((this.f10180I0 == 1 && m13030K2()) ? this.f10196Y0 : this.f10195X0);
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m13034Q2(@NonNull CheckableImageButton checkableImageButton) {
        this.f10191T0.setContentDescription(this.f10180I0 == 1 ? checkableImageButton.getContext().getString(C6840i.f26515r) : checkableImageButton.getContext().getString(C6840i.f26517t));
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: b1 */
    public final void mo12997b1(@NonNull Bundle bundle) {
        super.mo12997b1(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f10201z0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f10172A0);
        C2653a.b bVar = new C2653a.b(this.f10174C0);
        C2661i<S> c2661i = this.f10176E0;
        C2666n c2666nM13003o2 = c2661i == null ? null : c2661i.m13003o2();
        if (c2666nM13003o2 != null) {
            bVar.m12949b(c2666nM13003o2.f10218f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.m12948a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f10175D0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f10177F0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f10178G0);
        bundle.putInt("INPUT_MODE_KEY", this.f10180I0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f10181J0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f10182K0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f10183L0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f10184M0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f10185N0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f10186O0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f10187P0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f10188Q0);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        Window window = m23421o2().getWindow();
        if (this.f10179H0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f10192U0);
            m13024A2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m23471S().getDimensionPixelOffset(C6835d.f26365T);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f10192U0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC12568a(m23421o2(), rect));
        }
        m13031N2();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        this.f10173B0.m13075c2();
        super.mo6836d1();
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    @NonNull
    /* JADX INFO: renamed from: k2 */
    public final Dialog mo6837k2(Bundle bundle) {
        Dialog dialog = new Dialog(m23451I1(), m13028H2(m23451I1()));
        Context context = dialog.getContext();
        this.f10179H0 = m13015J2(context);
        this.f10192U0 = new C6502g(context, null, C6833b.f26335z, C6841j.f26549y);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C6842k.f26837f3, C6833b.f26335z, C6841j.f26549y);
        int color = typedArrayObtainStyledAttributes.getColor(C6842k.f26846g3, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f10192U0.m27685Q(context);
        this.f10192U0.m27694a0(ColorStateList.valueOf(color));
        this.f10192U0.m27693Z(C0400o0.m2298u(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f10199x0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f10200y0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) m23502j0();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
