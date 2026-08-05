import { render, screen } from '@testing-library/react';
import { describe, it, expect } from 'vitest';
import React from 'react';
import App from './App';

describe('AI Interview Portal App', () => {
  it('renders landing hero text when unauthenticated', () => {
    render(<App />);
    expect(screen.getByText(/Ace Your Next Technical Interview/i)).toBeDefined();
  });
});
