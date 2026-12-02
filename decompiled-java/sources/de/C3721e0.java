package de;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: de.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3721e0 extends C3724f0 {
    public C3721e0(Object obj, Field field, Class cls) {
        super(obj, field, Array.newInstance((Class<?>) cls, 0).getClass());
    }

    /* JADX INFO: renamed from: d */
    public final void m19268d(Collection collection) {
        Object[] objArr = (Object[]) m19283a();
        int length = objArr == null ? 0 : objArr.length;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) m19270f(), collection.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[length] = it.next();
            length++;
        }
        m19285c(objArr2);
    }

    /* JADX INFO: renamed from: e */
    public final void m19269e(Collection collection) {
        Object[] objArr = (Object[]) m19283a();
        int i10 = 0;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) m19270f(), (objArr == null ? 0 : objArr.length) + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[i10] = it.next();
            i10++;
        }
        m19285c(objArr2);
    }

    /* JADX INFO: renamed from: f */
    public final Class m19270f() {
        return m19284b().getType().getComponentType();
    }
}
