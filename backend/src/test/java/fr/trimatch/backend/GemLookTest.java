package fr.trimatch.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.trimatch.backend.model.Circle;
import fr.trimatch.backend.model.Triangle;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.GemLook;

@SpringBootTest
class GemLookTest {

	@Test
	public void WHEN_addShape_THEN_shapeAddedToList() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle();

		gemLook.addShape(circle);

		assertTrue(gemLook.getShapes().contains(circle));
	}

	@Test
	public void WHEN_getShapeAmount_THEN_returnShapeAmount() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle();

		gemLook.addShape(circle);

		assertEquals(1, gemLook.getShapesAmount());
	}

	@Test
	public void WHEN_calculateTotalArea_THEN_returnTotalArea() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", 0, 0, 6);
		Rectangle rectangle = new Rectangle("Rectangle", "Vert", 0, 0, 10, 10);
		Triangle triangle = new Triangle("Triangle", "Jaune", 0, 0, 5);

		gemLook.addShape(circle);
		gemLook.addShape(rectangle);
		gemLook.addShape(triangle);

		double totalArea = (Math.PI * Math.pow(6, 2)) + (10 * 10) + (5 * 5 * Math.sqrt(3)) / 4;
		;

		assertEquals(totalArea, gemLook.calculateTotalArea(), 1e-9);
	}

	@Test
	public void WHEN_calculateTotalPerimeter_THEN_returnTotalPerimeter() {
		GemLook gemLook = new GemLook();
		Circle circle = new Circle("Cercle", "Rouge", 0, 0, 6);
		Rectangle rectangle = new Rectangle("Rectangle", "Vert", 0, 0, 10, 10);
		Triangle triangle = new Triangle("Triangle", "Jaune", 0, 0, 5);

		gemLook.addShape(circle);
		gemLook.addShape(rectangle);
		gemLook.addShape(triangle);

		double totalPerimeter = (2 * Math.PI * 6) + (2 * (10 + 10)) + (3 * 5);
		;

		assertEquals(totalPerimeter, gemLook.calculateTotalPerimeter(), 1e-9);
	}

}
