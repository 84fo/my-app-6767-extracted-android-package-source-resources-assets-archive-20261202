package p477uf;

import androidx.annotation.NonNull;
import p477uf.InterfaceC11688b;
import tf.InterfaceC11371e;

/* JADX INFO: renamed from: uf.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC11688b<T extends InterfaceC11688b<T>> {
    @NonNull
    <U> T registerEncoder(@NonNull Class<U> cls, @NonNull InterfaceC11371e<? super U> interfaceC11371e);
}
