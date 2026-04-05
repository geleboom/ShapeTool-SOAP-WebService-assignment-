package com.assignment.shapetool.endpoint;

import com.assignment.shapetool.model.*;
import com.assignment.shapetool.exception.InvalidShapeParameterException;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

/**
 * ShapeTool SOAP Web Service - Calculates area of geometric shapes
 */
@Endpoint
public class ShapeToolEndpoint {

    private static final String NAMESPACE_URI = "http://www.woldia.edu/shapetool";

    // Circle Area
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "circleAreaRequest")
    @ResponsePayload
    public CircleAreaResponse circleArea(@RequestPayload CircleAreaRequest request) {
        double radius = request.getRadius();
        if (radius <= 0) {
            throw new InvalidShapeParameterException("Radius must be positive and greater than zero.");
        }
        double area = Math.PI * radius * radius;

        CircleAreaResponse response = new CircleAreaResponse();
        response.setArea(area);
        return response;
    }

    // Square Area
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "squareAreaRequest")
    @ResponsePayload
    public SquareAreaResponse squareArea(@RequestPayload SquareAreaRequest request) {
        double side = request.getSide();
        if (side <= 0) {
            throw new InvalidShapeParameterException("Side must be positive and greater than zero.");
        }
        double area = side * side;

        SquareAreaResponse response = new SquareAreaResponse();
        response.setArea(area);
        return response;
    }

    // Rectangle Area
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "rectangleAreaRequest")
    @ResponsePayload
    public RectangleAreaResponse rectangleArea(@RequestPayload RectangleAreaRequest request) {
        double length = request.getLength();
        double width = request.getWidth();
        if (length <= 0 || width <= 0) {
            throw new InvalidShapeParameterException("Length and width must be positive and greater than zero.");
        }
        double area = length * width;

        RectangleAreaResponse response = new RectangleAreaResponse();
        response.setArea(area);
        return response;
    }

    // Parallelogram Area
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "parallelogramAreaRequest")
    @ResponsePayload
    public ParallelogramAreaResponse parallelogramArea(@RequestPayload ParallelogramAreaRequest request) {
        double base = request.getBase();
        double height = request.getHeight();
        if (base <= 0 || height <= 0) {
            throw new InvalidShapeParameterException("Base and height must be positive and greater than zero.");
        }
        double area = base * height;

        ParallelogramAreaResponse response = new ParallelogramAreaResponse();
        response.setArea(area);
        return response;
    }

    // Triangle Area
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "triangleAreaRequest")
    @ResponsePayload
    public TriangleAreaResponse triangleArea(@RequestPayload TriangleAreaRequest request) {
        double base = request.getBase();
        double height = request.getHeight();
        if (base <= 0 || height <= 0) {
            throw new InvalidShapeParameterException("Base and height must be positive and greater than zero.");
        }
        double area = 0.5 * base * height;

        TriangleAreaResponse response = new TriangleAreaResponse();
        response.setArea(area);
        return response;
    }
}