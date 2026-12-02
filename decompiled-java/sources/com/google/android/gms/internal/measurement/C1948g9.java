package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1948g9 extends AbstractC2115p9 {
    public C1948g9(C2004j9 c2004j9, String str, Boolean bool, boolean z10) {
        super(c2004j9, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2115p9
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo10541a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C1985i8.f8501c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (C1985i8.f8502d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f8810b;
        String string = obj.toString();
        StringBuilder sb2 = new StringBuilder(str2.length() + 28 + string.length());
        sb2.append("Invalid boolean value for ");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(string);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
