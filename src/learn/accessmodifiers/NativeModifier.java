package learn.accessmodifiers;

public class NativeModifier {
    static {
        System.loadLibrary("native library path");
    }
    public native void m1();
}
