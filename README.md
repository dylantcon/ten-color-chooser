# TenColorChooser

A Java Swing color workbench: ten color rows, each with its own
`JColorChooser` picker, darken/brighten controls, and a live monospaced hex
readout (`0xRRGGBB`) computed by hand with bitwise channel math.

## Running

A Maven project targeting Java 8:

```
mvn package
java -jar target/TenColorChooser-0.jar
```

## License

MIT — see [LICENSE](LICENSE).
