package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Map;
import p361p9.AbstractC9975a;

/* JADX INFO: renamed from: com.google.firebase.messaging.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2879n0 extends AbstractC9975a {
    public static final Parcelable.Creator<C2879n0> CREATOR = new C2881o0();

    /* JADX INFO: renamed from: f */
    public Bundle f11376f;

    /* JADX INFO: renamed from: g */
    public Map<String, String> f11377g;

    public C2879n0(Bundle bundle) {
        this.f11376f = bundle;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public Map<String, String> m14997A3() {
        if (this.f11377g == null) {
            this.f11377g = C2852d.a.m14868a(this.f11376f);
        }
        return this.f11377g;
    }

    /* JADX INFO: renamed from: B3 */
    public final int m14998B3(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: C3 */
    public int m14999C3() {
        String string = this.f11376f.getString("google.original_priority");
        if (string == null) {
            string = this.f11376f.getString("google.priority");
        }
        return m14998B3(string);
    }

    /* JADX INFO: renamed from: D3 */
    public int m15000D3() {
        String string = this.f11376f.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(this.f11376f.getString("google.priority_reduced"))) {
                return 2;
            }
            string = this.f11376f.getString("google.priority");
        }
        return m14998B3(string);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        C2881o0.m15002c(this, parcel, i10);
    }
}
