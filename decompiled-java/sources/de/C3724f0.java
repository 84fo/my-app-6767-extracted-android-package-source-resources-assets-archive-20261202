package de;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: de.f0 */
/* JADX INFO: loaded from: classes2.dex */
public class C3724f0 {

    /* JADX INFO: renamed from: a */
    public final Object f15826a;

    /* JADX INFO: renamed from: b */
    public final Field f15827b;

    /* JADX INFO: renamed from: c */
    public final Class f15828c;

    public C3724f0(Object obj, Field field, Class cls) {
        this.f15826a = obj;
        this.f15827b = field;
        this.f15828c = cls;
    }

    /* JADX INFO: renamed from: a */
    public final Object m19283a() {
        try {
            return this.f15828c.cast(this.f15827b.get(this.f15826a));
        } catch (Exception e10) {
            throw new C3730h0(String.format("Failed to get value of field %s of type %s on object of type %s", this.f15827b.getName(), this.f15826a.getClass().getName(), this.f15828c.getName()), e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Field m19284b() {
        return this.f15827b;
    }

    /* JADX INFO: renamed from: c */
    public final void m19285c(Object obj) {
        try {
            this.f15827b.set(this.f15826a, obj);
        } catch (Exception e10) {
            throw new C3730h0(String.format("Failed to set value of field %s of type %s on object of type %s", this.f15827b.getName(), this.f15826a.getClass().getName(), this.f15828c.getName()), e10);
        }
    }
}
