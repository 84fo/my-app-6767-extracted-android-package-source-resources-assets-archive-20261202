package com.google.android.material.timepicker;

import android.text.InputFilter;
import android.text.Spanned;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.material.timepicker.b */
/* JADX INFO: loaded from: classes2.dex */
public class C2743b implements InputFilter {

    /* JADX INFO: renamed from: a */
    public int f10796a;

    public C2743b(int i10) {
        this.f10796a = i10;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        try {
            StringBuilder sb2 = new StringBuilder(spanned);
            sb2.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
            if (Integer.parseInt(sb2.toString()) <= this.f10796a) {
                return null;
            }
            return BuildConfig.FLAVOR;
        } catch (NumberFormatException unused) {
            return BuildConfig.FLAVOR;
        }
    }
}
