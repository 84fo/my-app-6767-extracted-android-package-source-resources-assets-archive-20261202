package p580y2;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: y2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13023a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f47725a;

    /* JADX INFO: renamed from: b */
    public final C13038p f47726b;

    /* JADX INFO: renamed from: c */
    public final int f47727c;

    public C13023a(int i10, C13038p c13038p, int i11) {
        this.f47725a = i10;
        this.f47726b = c13038p;
        this.f47727c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f47725a);
        this.f47726b.m49755b0(this.f47727c, bundle);
    }
}
