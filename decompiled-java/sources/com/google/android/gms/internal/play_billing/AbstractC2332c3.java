package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC2321b3;
import com.google.android.gms.internal.play_billing.AbstractC2332c3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2332c3<MessageType extends AbstractC2332c3<MessageType, BuilderType>, BuilderType extends AbstractC2321b3<MessageType, BuilderType>> implements InterfaceC2565x5 {
    protected transient int zza = 0;

    /* JADX INFO: renamed from: d */
    public static void m11709d(Iterable iterable, List list) {
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof C2368f6) {
            ((C2368f6) list).m11786d(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i10 = 0; i10 < size3; i10++) {
            Object obj = list2.get(i10);
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        throw new NullPointerException(str);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m11710b() {
        try {
            int iZzn = zzn();
            byte[] bArr = new byte[iZzn];
            boolean z10 = AbstractC2311a4.f9069b;
            C2563x3 c2563x3 = new C2563x3(bArr, 0, iZzn);
            mo12128a(c2563x3);
            c2563x3.m11554a();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public int mo11711c(InterfaceC2390h6 interfaceC2390h6) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2565x5
    /* JADX INFO: renamed from: e */
    public final AbstractC2508s3 mo11712e() {
        try {
            int iZzn = zzn();
            AbstractC2508s3 abstractC2508s3 = AbstractC2508s3.f9397b;
            byte[] bArr = new byte[iZzn];
            boolean z10 = AbstractC2311a4.f9069b;
            C2563x3 c2563x3 = new C2563x3(bArr, 0, iZzn);
            mo12128a(c2563x3);
            return C2464o3.m12011a(c2563x3, bArr);
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }
}
