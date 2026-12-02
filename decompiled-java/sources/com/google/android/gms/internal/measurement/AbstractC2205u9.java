package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC2205u9;
import com.google.android.gms.internal.measurement.AbstractC2223v9;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2205u9<MessageType extends AbstractC2223v9<MessageType, BuilderType>, BuilderType extends AbstractC2205u9<MessageType, BuilderType>> implements InterfaceC2154rc {
    /* JADX INFO: renamed from: k */
    public static void m11249k(List list, int i10) {
        int size = list.size() - i10;
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
        sb2.append("Element at index ");
        sb2.append(size);
        sb2.append(" is null.");
        String string = sb2.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i10) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m11250p(Iterable iterable, List list) {
        Charset charset = C2207ub.f8933a;
        iterable.getClass();
        if (iterable instanceof InterfaceC1875cc) {
            List listZza = ((InterfaceC1875cc) iterable).zza();
            InterfaceC1875cc interfaceC1875cc = (InterfaceC1875cc) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    int size2 = interfaceC1875cc.size() - size;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb2.append("Element at index ");
                    sb2.append(size2);
                    sb2.append(" is null.");
                    String string = sb2.toString();
                    int size3 = interfaceC1875cc.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        interfaceC1875cc.remove(size3);
                    }
                } else if (obj instanceof AbstractC2043la) {
                    interfaceC1875cc.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    AbstractC2043la.m10896h(bArr, 0, bArr.length);
                    interfaceC1875cc.zzb();
                } else {
                    interfaceC1875cc.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC2298zc) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof C1857bd) {
                ((C1857bd) list).m10078c(list.size() + size4);
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    m11249k(list, size5);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj3 = list2.get(i10);
            if (obj3 == null) {
                m11249k(list, size5);
            }
            list.add(obj3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2154rc
    /* JADX INFO: renamed from: A */
    public final /* synthetic */ InterfaceC2154rc mo11155A(byte[] bArr) {
        return mo10614l(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2154rc
    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ InterfaceC2154rc mo11156Q(byte[] bArr, C2224va c2224va) {
        return mo10615o(bArr, 0, bArr.length, c2224va);
    }

    /* JADX INFO: renamed from: l */
    public abstract AbstractC2205u9 mo10614l(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: o */
    public abstract AbstractC2205u9 mo10615o(byte[] bArr, int i10, int i11, C2224va c2224va);
}
