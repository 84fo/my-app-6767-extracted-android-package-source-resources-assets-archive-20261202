package me;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import je.C6866n;
import ke.AbstractC7154w;
import p270le.InterfaceC7538a;

/* JADX INFO: renamed from: me.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8053i {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7538a<File> f30208a = new a();

    /* JADX INFO: renamed from: me.i$a */
    public class a implements InterfaceC7538a<File> {
    }

    /* JADX INFO: renamed from: me.i$b */
    public static final class b extends AbstractC8046b {

        /* JADX INFO: renamed from: a */
        public final File f30209a;

        /* JADX INFO: renamed from: b */
        public final AbstractC7154w<EnumC8051g> f30210b;

        public /* synthetic */ b(File file, EnumC8051g[] enumC8051gArr, C8052h c8052h) {
            this(file, enumC8051gArr);
        }

        @Override // me.AbstractC8046b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileOutputStream mo32821a() {
            return new FileOutputStream(this.f30209a, this.f30210b.contains(EnumC8051g.APPEND));
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f30209a);
            String strValueOf2 = String.valueOf(this.f30210b);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20 + strValueOf2.length());
            sb2.append("Files.asByteSink(");
            sb2.append(strValueOf);
            sb2.append(", ");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }

        public b(File file, EnumC8051g... enumC8051gArr) {
            this.f30209a = (File) C6866n.m28866l(file);
            this.f30210b = AbstractC7154w.m29900l(enumC8051gArr);
        }
    }

    /* JADX INFO: renamed from: me.i$c */
    public static final class c extends AbstractC8047c {

        /* JADX INFO: renamed from: a */
        public final File f30211a;

        public /* synthetic */ c(File file, C8052h c8052h) {
            this(file);
        }

        @Override // me.AbstractC8047c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileInputStream mo32824b() {
            return new FileInputStream(this.f30211a);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f30211a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
            sb2.append("Files.asByteSource(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }

        public c(File file) {
            this.f30211a = (File) C6866n.m28866l(file);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC8046b m32836a(File file, EnumC8051g... enumC8051gArr) {
        return new b(file, enumC8051gArr, null);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8047c m32837b(File file) {
        return new c(file, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: c */
    public static void m32838c(File file, File file2) throws X {
        C6866n.m28863i(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        m32837b(file).m32823a(m32836a(file2, new EnumC8051g[0]));
    }

    /* JADX INFO: renamed from: d */
    public static void m32839d(File file) throws IOException {
        C6866n.m28866l(file);
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Unable to create parent directories of ");
        sb2.append(strValueOf);
        throw new IOException(sb2.toString());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: e */
    public static void m32840e(File file, File file2) throws X, IOException {
        C6866n.m28866l(file);
        C6866n.m28866l(file2);
        C6866n.m28863i(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        if (file.renameTo(file2)) {
            return;
        }
        m32838c(file, file2);
        if (file.delete()) {
            return;
        }
        if (file2.delete()) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 17);
            sb2.append("Unable to delete ");
            sb2.append(strValueOf);
            throw new IOException(sb2.toString());
        }
        String strValueOf2 = String.valueOf(file2);
        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 17);
        sb3.append("Unable to delete ");
        sb3.append(strValueOf2);
        throw new IOException(sb3.toString());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X */
    /* JADX INFO: renamed from: f */
    public static void m32841f(byte[] bArr, File file) throws X {
        m32836a(file, new EnumC8051g[0]).m32822b(bArr);
    }
}
