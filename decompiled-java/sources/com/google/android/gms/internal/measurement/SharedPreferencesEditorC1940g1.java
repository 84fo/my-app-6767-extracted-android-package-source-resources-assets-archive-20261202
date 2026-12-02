package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import ke.AbstractC7159y0;
import ke.C7149t0;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesEditorC1940g1 implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a */
    public boolean f8459a;

    /* JADX INFO: renamed from: b */
    public final Set f8460b;

    /* JADX INFO: renamed from: c */
    public final Map f8461c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SharedPreferencesC1959h1 f8462d;

    public /* synthetic */ SharedPreferencesEditorC1940g1(SharedPreferencesC1959h1 sharedPreferencesC1959h1, byte[] bArr) {
        Objects.requireNonNull(sharedPreferencesC1959h1);
        this.f8462d = sharedPreferencesC1959h1;
        this.f8459a = false;
        this.f8460b = new HashSet();
        this.f8461c = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m10581a(String str, Object obj) {
        if (obj != null) {
            this.f8461c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f8459a = true;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.f8459a) {
            this.f8462d.m10636a().clear();
        }
        SharedPreferencesC1959h1 sharedPreferencesC1959h1 = this.f8462d;
        Set set = this.f8460b;
        sharedPreferencesC1959h1.m10636a().keySet().removeAll(set);
        Map map = this.f8461c;
        for (Map.Entry entry : map.entrySet()) {
            sharedPreferencesC1959h1.m10636a().put((String) entry.getKey(), entry.getValue());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : sharedPreferencesC1959h1.m10637b()) {
            AbstractC7159y0 it = C7149t0.m29873d(set, map.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC1959h1, (String) it.next());
            }
        }
        return (!this.f8459a && set.isEmpty() && map.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
        m10581a(str, Boolean.valueOf(z10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f10) {
        m10581a(str, Float.valueOf(f10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i10) {
        m10581a(str, Integer.valueOf(i10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j10) {
        m10581a(str, Long.valueOf(j10));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        m10581a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        m10581a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.f8460b.add(str);
        return this;
    }
}
