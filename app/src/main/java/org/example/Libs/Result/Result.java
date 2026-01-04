package org.example.Libs.Result;

public sealed interface Result<T, E> permits Result.Ok, Result.Err {

    boolean isOk();
    boolean isErr();

    T unwrap();
    E unwrapErr();

    default T ok() throws IllegalStateException {
        if (isOk()) {
            return unwrap();
        }

        throw new IllegalStateException("Called ok() on Err");
    }

    default E err() throws IllegalStateException {
        if (isErr()) {
            return unwrapErr();
        }

        throw new IllegalStateException("Called err() on Ok");
    }

    static <T, E> Result<T, E> ok(T value) {
        return new Ok<>(value);
    }

    static <T, E> Result<T, E> err(E error) {
        return new Err<>(error);
    }

    record Ok<T, E>(T value) implements Result<T, E> {

        @Override
        public boolean isOk() {
            return true;
        }

        @Override
        public boolean isErr() {
            return false;
        }

        @Override
        public T unwrap() {
            return value;
        }

        @Override
        public E unwrapErr() {
            throw new IllegalStateException("Called unwrapErr() on Ok");
        }
    }

    record Err<T, E>(E error) implements Result<T, E> {

        @Override
        public boolean isOk() {
            return false;
        }

        @Override
        public boolean isErr() {
            return true;
        }

        @Override
        public T unwrap() {
            throw new IllegalStateException("Called unwrap() on Err: " + error);
        }

        @Override
        public E unwrapErr() {
            return error;
        }
    }
}
