package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C2665m<S> extends AbstractC2670r<S> {

    /* JADX INFO: renamed from: g0 */
    public int f10209g0;

    /* JADX INFO: renamed from: h0 */
    public InterfaceC2656d<S> f10210h0;

    /* JADX INFO: renamed from: i0 */
    public C2653a f10211i0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.m$a */
    public class a extends AbstractC2669q<S> {
        public a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC2669q
        /* JADX INFO: renamed from: a */
        public void mo13035a(S s8) {
            Iterator<AbstractC2669q<S>> it = C2665m.this.f10237f0.iterator();
            while (it.hasNext()) {
                it.next().mo13035a(s8);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d2 */
    public static <T> C2665m<T> m13037d2(InterfaceC2656d<T> interfaceC2656d, int i10, @NonNull C2653a c2653a) {
        C2665m<T> c2665m = new C2665m<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", interfaceC2656d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c2653a);
        c2665m.m23463O1(bundle);
        return c2665m;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        super.mo6933F0(bundle);
        if (bundle == null) {
            bundle = m23527t();
        }
        this.f10209g0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f10210h0 = (InterfaceC2656d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f10211i0 = (C2653a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NonNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f10210h0.m12964y2(layoutInflater.cloneInContext(new ContextThemeWrapper(mo17065v(), this.f10209g0)), viewGroup, bundle, this.f10211i0, new a());
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: b1 */
    public void mo12997b1(@NonNull Bundle bundle) {
        super.mo12997b1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f10209g0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f10210h0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f10211i0);
    }
}
